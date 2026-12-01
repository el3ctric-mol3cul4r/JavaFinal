/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
 * Puzzle: Abstract class that holds common attributes/methods of puzzles. Cannot be instantiated on its own.
 * @author Alex Frieders
 */
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Checkpoint {
    public static void checkUser(String userName) {
        /* The CheckUser method checks if a user already exists in the users.txt file.
        It receives the username as a parameter from the GameRunner class, and then
        runs a series of operations to verify the user's existence, or nonexistence.*/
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
