/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/
/**
 * Knights and Knaves: extends puzzle class
 * @author Alex Kaulfuss
 */
public class KnightsAndKnaves extends Puzzle implements Hintable {
    public KnightsAndKnaves() {
        super("Knights and Knaves", "Determine who is a knight and who is a knave.");
    }

    @Override 
    public Boolean checkAnswer(String answer) {
        if (answer == null) {
            return false;
        }
        
        String normalizedAnswer = answer.replaceAll("[\\s,]", "").toLowerCase();
        String expected = "knaveknightknave";
        if (normalizedAnswer.equals(expected)) {
            solved = true;
            return true;
        }
        return false;
    }
    @Override
    public String getHint() {
    return "Treyvon is a Knave.";
}
}