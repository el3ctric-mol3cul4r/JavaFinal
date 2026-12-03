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
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Checkpoint {
    /**
     * Checks whether a username is already saved and adds it to the user file if it is new.
     *
     * @param userName the username to check or save
     */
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
                    String line = scanner.nextLine();
                    int separator = line.indexOf('\t');
                    String savedUserName = separator >= 0 ? line.substring(0, separator) : line;
                    if (savedUserName.equalsIgnoreCase(userName)) {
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

    /**
     * Saves a user's progress, updating their existing record or adding a new one.
     *
     * @param userName the username whose progress is being saved
     * @param progress the progress value to save
     * @throws IOException if the user file cannot be read or written
     */
    public static void saveProgress(String userName, int progress) throws IOException {
        File file = new File("users.txt");
        List<String> lines = new ArrayList<>();
        boolean userFound = false;

        if (file.exists()) {
            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    int separator = line.indexOf('\t');
                    String savedUserName = separator >= 0 ? line.substring(0, separator) : line;
                    if (savedUserName.equalsIgnoreCase(userName)) {
                        if (!userFound) {
                            lines.add(savedUserName + "\t" + progress);
                            userFound = true;
                        }
                    } else {
                        lines.add(line);
                    }
                }
            }
        }

        if (!userFound) {
            lines.add(userName + "\t" + progress);
        }

        try (FileWriter writer = new FileWriter(file, false)) {
            for (String line : lines) {
                writer.write(line + System.lineSeparator());
            }
        }
    }
}
