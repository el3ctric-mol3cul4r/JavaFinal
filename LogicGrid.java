/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
* Creates the logicGrid, subclass of Puzzle.
* @author Charlie Sanchez
*/
import java.util.Random;

public class LogicGrid extends Puzzle {
    private String[] people;
    private String[] colors;
    private String[] pets;
    private String[] clues;
    private String[] correctAnswers;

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

        Random random = new Random();
        int puzzleNumber = random.nextInt(3) + 1;
        loadPuzzle(puzzleNumber);
    }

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

        /* concatenate the correct answers so you can compare them later. */
        correctAnswers = new String[3];
        for (int i = 0; i < 3; i++) {
            correctAnswers[i] = people[i] + "," + colors[i] + "," + pets[i];
        }
    }

    public void displayClues() {
        System.out.println("Here are the clues for this puzzle:");
        /* display the clues in a bulleted list. */
        for (String clue : clues) {
            System.out.println("- " + clue);
        }
    }

   @Override
    public void displayProgress() {
        displayClues();

        System.out.println("\nEnter your answers in this format:");
        System.out.println("Person,Color,Pet; Person,Color,Pet; Person,Color,Pet");
    }

    @Override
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
}

/* add the condition that lets the player try again if they mess up in gamerunner. */