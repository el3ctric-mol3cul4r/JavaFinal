import java.util.Scanner;

public class GameRunner {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Game! This is an escape room game where you will solve puzzles to escape.");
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
