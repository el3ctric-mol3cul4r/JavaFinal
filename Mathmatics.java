/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/3/26
**/
/**
 * Mathmatics class is a subclass of Puzzle and it handles the specific puzzle of Mathmatics
 * Author: Treyvon Pearson
 */
import java.util.ArrayList;
import java.util.Random;
public class Mathmatics extends Puzzle implements Hintable {
    private ArrayList<String> questionList = new ArrayList<>();
    private ArrayList<String> answerList = new ArrayList<>();
    private Random rNumber = new Random();
    private int currentQuestion = 0;
    private int correctMathAnswers = 0;
    /* needed to track if current question has been displayed */
    private boolean questionDisplayed = false;

    /** Mathmatics constructor 
     * @param name the name of the item - String
     * @param instuctions the instructions of the puzzle - String
     */
    public Mathmatics(String name, String instructions) {
        super(name, instructions);
        questionList.add("What is 4 * 4");
        answerList.add("16");
        questionList.add("What is 2 * 6");
        answerList.add("12");
        questionList.add("What is 3 * 6");
        answerList.add("18");
        questionList.add("What is 5 + 4");
        answerList.add("9");
        questionList.add("What is 26 + 13 ");
        answerList.add("39");
        questionList.add("What is 12 * 3");
        answerList.add("36");
    }
    
    /** getRandomQuestion gets a random question with random number
     * @return returns the random question according ot the question index
     */
    public String getRandomQuestion() {
        int randomIndex = rNumber.nextInt(questionList.size());
        currentQuestion = randomIndex;
        return questionList.get(randomIndex);
    }

    @Override
    public void displayProgress() {
        if (!questionDisplayed) {
            System.out.println("\n" + getRandomQuestion() + "?");
            questionDisplayed = true;
        }
    }

    /** checkanswer abstract method from the Puzzle class. THe method checks if the correct answer is entered 
     * @return solved, a boolean that determines if the puzzle can be determined as solved 
     */
    @Override
    public Boolean checkAnswer(String answer) {
        if (currentQuestion < answerList.size()) {
            if (answer == null || answer.trim().isEmpty()) {
                return false;
            }

            if (answer.trim().equals(answerList.get(currentQuestion))) {
                correctMathAnswers++;

                /* removes the current question and its answer from the list */
                questionList.remove(currentQuestion);
                answerList.remove(currentQuestion);

                /* allows the next question to be displayed */
                questionDisplayed = false;

                /* if the question list is empty, it has been solved */
                if (questionList.isEmpty()) {
                    solved = true;
                }

                if (correctMathAnswers >= answerList.size()) {
                    solved = true;
                }

                return true;
            }
        }

        return false;
    }
    @Override
    public String getHint() {
    return "Come on, dude, did you graduate middle school?";
}
}