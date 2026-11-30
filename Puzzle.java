public abstract class Puzzle {
    private String name;
    private String instructions;
    private Boolean solved;

    public Puzzle(String name, String instructions) {
        this.name = name;
        this.instructions = instructions;
        this.solved = false;
    }

    /* each subclass overwrites this as needed */
    public abstract Boolean checkAnswer(String answer);

    public Boolean isSolved() {
        return solved;
    }

    public String getName() {
        return name;
    }

    public String getInstructions() {
        return instructions;
    }
}