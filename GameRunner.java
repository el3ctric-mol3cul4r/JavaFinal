/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/
import java.util.Scanner;

public class GameRunner {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Game! This is an escape room game where you will solve puzzles to escape.");
        /* Prompt the user for their username using the getUserName() method,
        which is listed further down in the file. If the user types 'quit', the game will exit.
        Anything else will be treated as a valid username, and then is passed to the Checkpoint class. */
        String userName = getUserName();
        if (userName.equalsIgnoreCase("quit")) {
            return;
        }

        Checkpoint.checkUser(userName);
        System.out.println("Hello, " + userName + "!");
    }

    public static String getUserName() {
        System.out.print("Enter your username, or type 'quit' to exit: ");
        return sc.nextLine().trim();
    }
}
