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
public abstract class Puzzle implements Hintable {
    private String name;
    private String instructions;
    protected Boolean solved;

    /**
     * The class constructor. Assigns a name, instructions, and a solved status.
     * @author Charlie Sanchez
     */
    public Puzzle(String name, String instructions) {
        this.name = name;
        this.instructions = instructions;
        this.solved = false;
    }

    /**
     * Each subclass will overwrite this method with their own way of checking the puzzle.
     * @param answer (String) - Represents the answer for that puzzle.
     * @return Boolean - Assigns a different value to solved. 
     * @author Charlie Sanchez
     */
    public abstract Boolean checkAnswer(String answer);

    /**
     * Returns whether or not the puzzle is solved.
     * @return Boolean - Returns true or false.
     * @author Charlie Sanchez
     */
    public Boolean isSolved() {
        return solved;
    }

    /**
     * Returns the puzzle's name.
     * @return String - returns the name.
     * @author Charlie Sanchez
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the puzzle's instructions.
     * @return String - returns text.
     * @author Charlie Sanchez
     */
    public String getInstructions() {
        return instructions;
    }

    public void displayProgress() {
    /* nothing to display unless passed */
    }
}