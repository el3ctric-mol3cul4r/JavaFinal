import java.util.Scanner;

public class GameRunner {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Hello");
    }

    public static String getUserName() {
        System.out.print("Enter your username, or type 'quit' to exit: ");
        String userName = sc.nextLine();
        return userName;
    }

}
