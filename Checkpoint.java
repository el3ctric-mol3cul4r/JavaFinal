import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Checkpoint {
    public static void checkUser(String userName) {
        File file = new File("users.txt");
        boolean alreadyExists = false;

        try {
            if (file.exists()) {
                Scanner scanner = new Scanner(file);
                while (scanner.hasNextLine()) {
                    if (scanner.nextLine().equalsIgnoreCase(userName)) {
                        alreadyExists = true;
                        break;
                    }
                }
                scanner.close();
            }

            if (alreadyExists) {
                System.out.println("User '" + userName + "' already exists in users.txt.");
            } else {
                FileWriter writer = new FileWriter(file, true);
                writer.write(userName + "\n");
                writer.close();
                System.out.println("Saved user: " + userName);
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
