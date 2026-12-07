/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
/**
* Creates the logicGrid, subclass of Puzzle.
* @author Charlie Sanchez
*/
public class LogicGrid extends Puzzle implements Hintable {
    private String[] people;
    private String[] colors;
    private String[] pets;
    private String[] clues;
    private String[] correctAnswers;
    /* needed to output cluesDisplayed only once */
    private boolean cluesDisplayed = false;
    /* sets the puzzle to solved. */
    protected void setSolved(boolean solved) {
        this.solved = solved;
    }
    /**
     * Creates the logicGrid and picks a random one.
     * @author Charlie Sanchez, GPT-6
     * Chat-GPT helped me with the randomization here. I wasn't sure how to implement it.
     */
    public LogicGrid(String name, String instructions) {
        super(name, instructions);
        /* randomization */
        Random random = new Random();
        int puzzleNumber = random.nextInt(3) + 1;
        loadPuzzle(puzzleNumber);
        createCorrectAnswers();
    }
    /**
     * Loads a selected puzzle depending on the number given by the randomization. 
     * @author Charlie Sanchez 
     */
    private void loadPuzzle(int puzzleNumber) {
        switch(puzzleNumber) {
            case 1: 
                people = new String[]{"David", "Lucy", "Rebecca"};
                colors = new String[]{"Yellow", "Purple", "Blue"};
                pets = new String[]{"Dog", "Cat", "Shark"};
                clues = new String[]{"David owns the dog.", "Lucy likes purple.", "Rebecca owns the shark."};
                break;
            case 2: 
                people = new String[]{"Nick", "Bob", "Paul"};
                colors = new String[]{"Yellow", "Blue", "Green"};
                pets = new String[]{"Worm", "Horse", "Rat"};
                clues = new String[]{"Nick likes dirt.", "Paul does not like blue.", "Bob owns a stable."};
                break;
            case 3: 
                people = new String[]{"Carlos", "Daniel", "Sam"};
                colors = new String[]{"Black", "Red", "White"};
                pets = new String[]{"Dog", "Fish", "Ferret"};
                clues = new String[]{"Carlos is a vampire.", "Daniel is a pescatarian.", "Sam wears white and is scared of dogs."};
                break;
        }
    }
    /**
     * Shuffles the order of the items displayed in the clues lists,
     * Since the answers are in the correct order originally.
     * @author Charlie Sanchez, GPT-6
     * Chat-GPT helped me with the shuffling/randomization.
     */
    private void shuffleLists() {
        Collections.shuffle(Arrays.asList(people));
        Collections.shuffle(Arrays.asList(colors));
        Collections.shuffle(Arrays.asList(pets));
    }
    /**
     * Displays the people, colors, pets, and clues in each puzzle.
     * @author Charlie Sanchez
     */
    public void displayClues() {
        shuffleLists();
        System.out.println("\nHere are the people:");
        /* display the people in a bulleted list. */
        for (String person : people) {
            System.out.println("- " + person);
        }
        System.out.println("\nHere are the colors:");
        /* display the colors in a bulleted list. */
        for (String color : colors) {
            System.out.println("- " + color);
        }
        System.out.println("\nHere are the pets:");
        /* display the pets in a bulleted list. */
        for (String pet : pets) {
            System.out.println("- " + pet);
        }
        System.out.println("Here are the clues for this puzzle:");
        /* display the clues in a bulleted list. */
        for (String clue : clues) {
            System.out.println("- " + clue);
        }
    }
    /**
     * Creates the correct answers for each puzzle.
     * @author Charlie Sanchez
     */
    private void createCorrectAnswers() {
        correctAnswers = new String[3];
        /* concatenate the correct answers so you can compare them later. */
        for (int i = 0; i < 3; i++) {
            correctAnswers[i] = people[i] + "," + colors[i] + "," + pets[i];
        }
    }
   @Override
   /**
     * Overrides the displayProgress method.
     * @author Charlie Sanchez
     */
    public void displayProgress() {
        /* if the clues have not been displayed yet, display only once on the first try. */
        if (!cluesDisplayed) {
        displayClues();
    }
        /* give the user instructions on how to enter their answers. */
        System.out.println("\nEnter your answers in this format:");
        System.out.println("Person,Color,Pet; Person,Color,Pet; Person,Color,Pet");
        cluesDisplayed = true;
    }
    @Override
    /**
     * Overrides puzzle's checkAnswer method.
     * @param answer (String) - the answer the user inputs.
     * @returns Boolean - true or false for the solved variable. 
     * @throws Exception - Any input that is invalid.
     * @author Charlie Sanchez
     */
    public Boolean checkAnswer(String answer) {
        try {
            if (answer == null || answer.trim().isEmpty()) {
                setSolved(false);
                return false;
            }
            String[] guesses = answer.split(";");
            /* check if the person entered three sets of guesses. */
            if (guesses.length != 3) {
                setSolved(false);
                return false;
            }
            /* track which answers have been matched in a boolean list */
            boolean[] matched = new boolean[3];
            for (int i = 0; i < guesses.length; i++) {
                /* separate the guessed name, color, and pet in each set. */
                String[] attributes = guesses[i].split(",");
                /* if an attribute is missing in a set, return false. */
                if (attributes.length != 3) {
                    setSolved(false);
                    return false;
                }
                /* remove spaces around each attribute */
                String guessedAnswer = attributes[0].trim() + "," + attributes[1].trim() + "," + attributes[2].trim();
                boolean found = false;
                /* check the three attributes and ignore uppercase. Return false if they do not equal. */
                for (int j = 0; j < correctAnswers.length; j++) {
                    if (!matched[j] && guessedAnswer.equalsIgnoreCase(correctAnswers[j])) {
                        matched[j] = true;
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    setSolved(false);
                    return false;
                }
            }
            /* if all attributes match, return true. */
                setSolved(true);
                return true;
        } catch (Exception e) {
            System.out.println("Invalid input. Please try again.");
            setSolved(false);
            return false;
        }
    }
    @Override
    /**
     * Overrides the hintable getHint method.
     * @returns String - The hint. 
     * @author Charlie Sanchez
     */
    public String getHint() {
    return "Make sure you follow the format exactly. Don't be afraid to try multiple times.";
}
}