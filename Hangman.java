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

public class Hangman extends Puzzle {
    public Hangman() {
        super("Hangman", "Find the hidden word... before your little friend dies!");
    }
 @Override 
public Boolean checkAnswer(String answer) {
    if (answer == null) {
        return false;
    }
    
    String normalizedAnswer = answer.replaceAll("[\\s,]", "").toLowerCase();
    String expected = "knaveknightknave";
    return normalizedAnswer.equals(expected);
}

    
