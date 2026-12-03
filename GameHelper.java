public class GameHelper {
    /**
     * Generic function that runs a puzzle.
     * @author Charlie Sanchez, GPT-6
     * Chat-GPT helped me with the logic and flow of this function.
     */
    public static boolean runPuzzle(Puzzle puzzle) {

        System.out.println("\n" + puzzle.getName());
        System.out.println(puzzle.getInstructions());

        while (!puzzle.isSolved()) {

            if (GameRunner.timeIsUp()) {
                return false;
            }

            /* needed for hangman */
            puzzle.displayProgress(); 

            System.out.print("Enter your answer: ");
            String answer = GameRunner.sc.nextLine().trim();

            boolean correct = puzzle.checkAnswer(answer);
            
            /* AI help to print hangman-specific feedback. */
            if (puzzle instanceof Hangman) {
                if (puzzle.isSolved()) {
                    System.out.println("You solved the word!");
                }
            } else {
                if (correct && puzzle.isSolved()) {
                    System.out.println("Correct! Puzzle solved!");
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