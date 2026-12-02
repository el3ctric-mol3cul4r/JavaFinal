/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/
import java.io.IOException;
import java.util.Scanner;

public class GameRunner {
    static Scanner sc = new Scanner(System.in);
    static final int runTime = 15 * 60;
    static final int totalPuzzles = 5;
    static int checkpoint = 0;
    static final String escapeCode = 63574;
    static String userName;

    public static void main(String[] args) {
        System.out.println("Welcome to the Murderous Puzzles Escape Room. What is your name?");
        /* put in the stuff checking for a user here */
        boolean Playing = true; 

        while(Playing) {
            System.out.println("Main menu");
            System.out.println("1. Start New Game");
            System.out.println("2. Continue Game");
            System.out.println("3. Quit Game")
            
            System.out.print("Choose a menu option: ");
            String menuChoice = sc.nextLine.trim();

            switch(menuChoice) {
                case "1": 
                    checkpoint = 0;
                    startGame();
                    break;
                case "2": 
                    /* get checkpoint from checkpoint class */
                    startGame();
                    break;
                case "3": 
                    System.out.print("Hope to see you sometime soon.")
                    Playing = false;
                    break;
            }
        }
    }
}
