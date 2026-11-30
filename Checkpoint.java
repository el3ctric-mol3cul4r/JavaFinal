import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Checkpoint {
    public static void main(String[] args) {
        File file = new File("users.txt");

        while (true) {
            String userName = GameRunner.getUserName();

            if (userName.equalsIgnoreCase("quit")) {
                break;
            }

            // 1. Check if userName already exists in users.txt
            boolean alreadyExists = false;
            if (file.exists()) {
                try {
                    Scanner sc = new Scanner(file);
                    while (sc.hasNextLine()) {
                        if (sc.nextLine().equalsIgnoreCase(userName)) {
                            alreadyExists = true;
                            break;
                        }
                    }
                    sc.close();
                } catch (Exception e) {
                    System.out.println("An error occurred: " + e.getMessage());
                }
            }

            // 2. Append userName if it is new
            if (alreadyExists) {
                System.out.println("User '" + userName + "' already exists.");
            } else {
                try {
                    FileWriter writer = new FileWriter(file, true);
                    writer.write(userName + "\n");
                    writer.close();
                    System.out.println("Saved user: " + userName);
                } catch (Exception e) {
                    System.out.println("An error occurred: " + e.getMessage());
                }
            }
        }
    }
}