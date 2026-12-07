/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
* Writes users to the users.txt file, then reads the file if it is populated.
* @author Charlie Sanchez, Alex Frieders
*/
import java.io.*;
import java.util.ArrayList;

public class Checkpoint {
    /* create the users.txt file */
    static final String fileName = "users.txt";

    /**
     * Writes the user's name and checkpoint into the file.
     * @param username (String) - The user's name that they give in GameRunner.
     * @param checkpoint (int) - The checkpoint number the user leaves off on after a game.
     * @throws IOException - Used when file is not found or operation fails.
     * @throws InvalidCheckpointException - Used if the user changes their checkpoint to an invalid number.
     * @author Charlie Sanchez, Alex Frieders
     */
    public static void saveCheckpoint(String username, int checkpoint)
        throws IOException, InvalidCheckpointException {

        if (checkpoint < 0 || checkpoint > 5) {
            throw new InvalidCheckpointException("Checkpoint must be between 0 and 5.");
        }

        File file = new File(fileName);
        ArrayList<String> saves = new ArrayList<>();

        if (file.exists()) {
            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;
            while ((line = reader.readLine()) != null) {
                saves.add(line);
            }

            reader.close();
        }

        boolean found = false;

        for (int i = 0; i < saves.size(); i++) {
            String[] data = saves.get(i).split(",", 2);

            if (data[0].equalsIgnoreCase(username)) {
                saves.set(i, username + "," + checkpoint);
                found = true;
                break;
            }
        }

        if (!found) {
            saves.add(username + "," + checkpoint);
        }

        PrintWriter writer = new PrintWriter(new FileWriter(file));

        for (String save : saves) {
            writer.println(save);
        }

        writer.close();
    }

    public static int loadCheckpoint(String username)
            throws IOException, InvalidCheckpointException {

        File file = new File(fileName);

        if (!file.exists()) {
            return 0;
        }

        BufferedReader reader = new BufferedReader(new FileReader(file));

        String line;

        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",", 2);

            if (data[0].equalsIgnoreCase(username)) {
                int savedCheckpoint = Integer.parseInt(data[1]);
                reader.close();

                if (savedCheckpoint < 0 || savedCheckpoint > 5) {
                    throw new InvalidCheckpointException("Your checkpoint is invalid.");
                }
                return savedCheckpoint;
            }
        }

        reader.close();
        return 0;
    }
}
