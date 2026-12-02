import java.util.ArrayList;
import java.util.Random;
/**
 * Mathmatics class is a subclass of Puzzle and it handles the specific puzzle of mathmatics
 */
public class Mathmatics extends Puzzle {
    private ArrayList<String> questionList = new ArrayList<>();
    private ArrayList<String> answerList = new ArrayList<>();
    private Random rNumber = new Random();
    private int currentQuestion = 0;
    
    public Mathmatics(String name, String instructions) {
        super(name, instructions);
        questionList.add("What is 4 * 4");
        answerList.add("16");
        questionList.add("What is 2 * 6");
        answerList.add("12");
        questionList.add("What is 3 * 6");
        answerList.add("18");
    }
    /** getRandomQuestion gets a random question with random number
     * @return returns the random question according ot the question index
     */
    public String getRandomQuestion() {
        int randomIndex = rNumber.nextInt(questionList.size());
        currentQuestion = randomIndex;
        return questionList.get(randomIndex);
    }
    /** checkanswer abstract method from the Puzzle class. THe method checks if the correct answer is entered 
     * @return correct, a boolean that determines if a question is correct.
     */
    @Override
    public Boolean checkAnswer(String answer) {
        if (currentQuestion < answerList.size()) {
        boolean correct = answer.trim().equals(answerList.get(currentQuestion));
        return correct;
        }
        return false;
    }
}

