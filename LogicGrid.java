public class LogicGridPuzzle extends Puzzle {

    /* these are all in the correct order. */
    private String[] people = {"David", "Lucy", "Rebecca"};

    private String[] colors = {"Yellow", "Purple", "Blue"};

    private String[] pets = {"Dog", "Cat", "Shark"};

    protected void setSolved(boolean solved) {
        this.solved = solved;
    }

    public LogicGridPuzzle(String name, String instructions) {
        super(name, instructions);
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