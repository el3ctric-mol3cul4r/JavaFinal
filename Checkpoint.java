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
    public static void saveCheckpoint(String username, int checkpoint, int remainingTime)
        throws IOException, InvalidCheckpointException {
        /* makes sure the checkpoint is valid, else, throws custom exception */
        if (checkpoint < 0 || checkpoint > 5) {
            throw new InvalidCheckpointException("Checkpoint must be between 0 and 5.");
        }
        /* makes sure the time is between 0 and 7 minutes */
        if (remainingTime < 0 || remainingTime > 420) {
            throw new InvalidCheckpointException("Remaining time is invalid.");
        }
        /* creates the save file object */
        File file = new File(fileName);
        /* creates an array list for temporary user saves */
        ArrayList<String> saves = new ArrayList<>();
        /* checks if the file object exists */
        if (file.exists()) {
            /* if so, opens the file object to read from it. */
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            /* reads lines until there are no more lines to read. AI was used for this line. */
            while ((line = reader.readLine()) != null) {
                saves.add(line);
            }
            /* closes the file when it is no longer being read from. */
            reader.close();
        }
        /* tracks if the username is found in the file. */
        boolean found = false;
        /* loops through the saves arraylist. */
        for (int i = 0; i < saves.size(); i++) {
            /* splits each line into three parts. 
            data[0] is username, data[1] is checkpoint, data[2] is time. */
            String[] data = saves.get(i).split(",");
            /* if the username on the line matches the username given, */
            if (data[0].equalsIgnoreCase(username)) {
                /* overwrite the user's new checkpoint */
                saves.set(i, username + "," + checkpoint + "," + remainingTime);
                /* set the found variable to true. */
                found = true;
                /* stop looping through the arraylist. */
                break;
            }
        }
        /* if the username is not found, add a new save. */
        if (!found) {
            saves.add(username + "," + checkpoint + "," + remainingTime);
        }
        /* open the file for writing the new save(s). */
        PrintWriter writer = new PrintWriter(new FileWriter(file));
        
        /* for each user and checkpoint in saves, */
        for (String save : saves) {
            /* add their info on a separate line in the file. */
            writer.println(save);
        }
        /* close the file after finishing. */
        writer.close();
    }
    
    /**
     * Loads the user's name and checkpoint, using the username to search.
     * @param username (String) - The user's name that they give in GameRunner.
     * @throws IOException - Used when file is not found or operation fails.
     * @throws InvalidCheckpointException - Used if the user changes their checkpoint to an invalid number.
     * @author Charlie Sanchez, Alex Frieders
     */
    public static int loadCheckpoint(String username)
        throws IOException, InvalidCheckpointException {
        /* creates the file object */
        File file = new File(fileName);
        /* if no file exists, return 0, indicating no saved progress. */
        if (!file.exists()) {
            return 0;
        }
        /* open the file object to read from it. */
        BufferedReader reader = new BufferedReader(new FileReader(file));

        String line;
        /* reads lines until there are no more lines to read. AI was used for this line.*/
        while ((line = reader.readLine()) != null) {
            /* splits each line into three parts. 
            data[0] is username, data[1] is checkpoint, data[2] is time. */
            String[] data = line.split(",");
            /* checks if the username matches. */
            if (data[0].equalsIgnoreCase(username)) {
                /* converts the savedCheckpoint in the file to an integer. */
                int savedCheckpoint = Integer.parseInt(data[1]);
                /* closes the file as it finished searching. */
                reader.close();
                /* Checks if the savedCheckpoint is valid. */
                if (savedCheckpoint < 0 || savedCheckpoint > 5) {
                    /* If it isn't, it throws an exception. */
                    throw new InvalidCheckpointException("Your checkpoint is invalid.");
                }
                /* passes the checkpoint number to GameRunner. */
                return savedCheckpoint;
            }
        }
        /* closes the file when it is no longer being read from. */
        reader.close();
        /* if no save file data exists, the user has no progress, so return checkpoint 0. */
        return 0;
    }
    
    /**
    * Loads the remaining time saved for a player.
    * @param username The player's username.
    * @return The remaining time in seconds.
    * @author Charlie Sanchez, GPT-6
    * Chat-GPT helped me with all the timer-related stuff and saving.
    */
    public static int loadTimeRemaining(String username)
        throws IOException {
        File file = new File(fileName);
        /* return the original time if there is no save file. */
        if (!file.exists()) {
            return 420;
        }
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        /* search through the save file. */
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",", 3);
            /* find the player's username. */
            if (data[0].equalsIgnoreCase(username)) {
                reader.close();
                /* if this is an older save with no timer, give them 7 minutes. */
                if (data.length < 3) {
                    return 420;
                }
                /* convert the same time into an integer. */
                return Integer.parseInt(data[2].trim());
            }
        }
        reader.close();
        /* if the player does not exist, return 7 minutes. */
        return 420;
    }
}
