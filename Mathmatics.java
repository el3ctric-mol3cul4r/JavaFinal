import java.util.ArrayList;
import java.util.Random;
/**
 * Mathmatics class is a subclass of Puzzle and it handles the specific puzzle of mathmatics
 */
public class Mathmatics extends Puzzle {
    private ArrayList<String> questionsList = new ArrayList<>();
    private ArrayList<String> answersList = new ArrayList<>();
    private Random rNumber = new Random();
    private int randomQuestionNumber = rNumber.nextInt(questionsList.size());
    private int questionOrder = 0;
    
    public Mathmatics(String name, String instructions) {
        super(name, instructions);
        questionsList.add("What is 4 * 4");
        answersList.add("16");
        questionsList.add("What is 2 * 6");
        answersList.add("12");
        questionsList.add("What is 3 * 6");
    }
    @Override
    public Boolean checkAnswer(String answer) {
        for (int i=0; i < questionsList.size(); i++) {
            if (answer.equals(answersList.get(i))) {
                i++;
            }
        }
        return false;
    }
}