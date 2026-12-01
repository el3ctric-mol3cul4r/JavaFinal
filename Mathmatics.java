import java.util.ArrayList;
import java.util.Random;
public class Mathmatics extends Puzzle {
    private ArrayList<String> questionsList = new ArrayList<>();
    private ArrayList<Integer> answersList = new ArrayList<>();
    private Random rNumber = new Random();
    private int randomQuestionNumber = rNumber.nextInt(questionsList.size());
    public Mathmatics(String name, String instructions) {
        super(name, instructions);
        questionsList.add("What is 4 * 4");
        answersList.add(16);
        questionsList.add("What is 2 * 6");
        answersList.add(12);
    }
    @Override
    public Boolean checkAnswer(String answer) {
        return false;
    }
}