import java.util.Random;

public class LogicGrid extends Puzzle {
    private String[] people;
    private String[] colors;
    private String[] pets;
    private String[] clues;
    privateString[]correctAnswers;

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
    }

    @Override
    public Boolean checkAnswer(String answer) {
        String[] guesses = answer.split(";");
        /* check if the person entered three sets of guesses. */
        if (guesses.length != 3) {
            setSolved(false);
            return false;
        }

        for (int i = 0; i < 3; i++) {
            /* separate the guessed name, color, and pet in each set. */
            String[] attributes = guesses[i].split(",");
            /* if an attribute is missing in a set, return false. */
            if (attributes.length != 3) {
                setSolved(false);
                return false;
            }

            /* remove spaces around each attribute */
            String guessedName = attributes[0].trim();
            String guessedColor = attributes[1].trim();
            String guessedPet = attributes[2].trim();

            /* check the three attributes and ignore uppercase. Return false if they do not equal. */
            if (!guessedName.equalsIgnoreCase(people[i]) ||
                !guessedColor.equalsIgnoreCase(colors[i]) ||
                !guessedPet.equalsIgnoreCase(pets[i])) {

                return false;
            }
        }

    /* if all attributes match, return true. */
        setSolved(true);
        return true;
    }
}

/* add the condition that lets the player try again if they mess up. also, add the hints in the instructions somewhere. */