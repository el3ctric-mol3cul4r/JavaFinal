/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
 * Hangman: extends puzzle class
 * @author Alex Kaulfuss
 */
//AI (gemini) was used for minor logic and debugging
import java.util.Arrays;

public class Hangman extends Puzzle implements Hintable{
    private String correctAnswer = "puzzling";
    private int numOfGuesses = 100;
    private char[] wordState;

    public Hangman() {
        super("Hangman", "Find the hidden word... before your little friend dies!");
        
        // Initializing wordState inside the constructor
        this.wordState = new char[correctAnswer.length()];
        Arrays.fill(this.wordState, '_');
    }

    @Override 
    public Boolean checkAnswer(String answer) {
        if (answer == null || answer.isEmpty()) {
            return false;
        }

        String normalized = answer.replaceAll("[\\s,]", "").toLowerCase();

        //User guessed the entire word
        if (normalized.equals(correctAnswer)) {
            this.solved = true; 
            return true;
        }

        //User guessed a single letter
        if (normalized.length() == 1) {
            char guessedChar = normalized.charAt(0);
            boolean found = false;

            for (int i = 0; i < correctAnswer.length(); i++) {
                if (correctAnswer.charAt(i) == guessedChar) {
                    wordState[i] = guessedChar;
                    found = true;
                }
            }

            if (!found) {
                numOfGuesses--;
            }

            return found; // Returns true if the letter was in the word
        }

        // Incorrect full-word guess
        numOfGuesses--;
        return false;
    }

    public char[] getWordState() {
        return wordState;
    }

    public int getNumOfGuesses() {
        return numOfGuesses;
    }
     @Override
    public String getHint() {
    return "The word contains a z...";}

     /* prints the progress towards the word. */
    @Override
    public void displayProgress() {
        System.out.print("Word: ");

        for (char letter : wordState) {
            System.out.print(letter + " ");
        }

        System.out.println();
        System.out.println("Guesses remaining: " + numOfGuesses);
    }

}