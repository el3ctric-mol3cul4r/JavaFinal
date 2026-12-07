/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
 * GameHelper: Manager class that handles game checking and display.
 * @author Charlie Sanchez
 */
public class GameHelper {
    /**
     * Generic function that runs a puzzle.
     * @author Charlie Sanchez, GPT-6
     * Chat-GPT helped me with the logic and flow of this function.
     */
    public static boolean runPuzzle(Puzzle puzzle) {
        System.out.println("\n" + puzzle.getName());
        System.out.println(puzzle.getInstructions());
        /* correct/incorrect checking loop continues while the puzzle is unsolved
        and time has not run out yet. */
        while (!puzzle.isSolved()) {
            if (GameRunner.timeIsUp()) {
                return false;
            }
            /* needed for hangman */
            puzzle.displayProgress(); 
            System.out.print("Enter your answer: ");
            String answer = GameRunner.getInput();
            if (answer.equalsIgnoreCase("hint")) {
                System.out.println(puzzle.getHint());
            continue;
}

            boolean correct = puzzle.checkAnswer(answer);
            /* AI help to print hangman-specific feedback. */
            if (puzzle instanceof Hangman) {
                if (puzzle.isSolved()) {
                    System.out.println("You solved the word!");
                }
            } else {
                /* prints out if the whole puzzle is solved */
                if (correct && puzzle.isSolved()) {
                    System.out.println("Correct! Puzzle solved!");
                /* prints out after every correct answer, e.g. in math */
                } else if (correct) {
                    System.out.println("Correct, next question.");
                } else {
                    System.out.println("Incorrect, try again.");
                }
            }
        }
        return true;
    }
}