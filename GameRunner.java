import java.util.Scanner;

public class GameRunner {
    public static void main(String[] args) {
        System.out.print("Hello");
    }

    public static String getUserName() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String userName = sc.nextLine();
        sc.close();
        return userName;
    }

}
