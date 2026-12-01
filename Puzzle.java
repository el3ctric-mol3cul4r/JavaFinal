/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
 * Puzzle: Abstract class that holds common attributes/methods of puzzles. Cannot be instantiated on its own.
 * @author Charlie Sanchez
 */
public abstract class Puzzle {
    private String name;
    private String instructions;
    private Boolean solved;

    /**
     * 
     * @author Charlie Sanchez
     */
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