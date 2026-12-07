/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/**
 * InvalidCheckpointException : Custom exception class thrown in checkpoint.java when loading user data.
 * @author Charlie Sanchez
 */
public class InvalidCheckpointException extends Exception {
    public InvalidCheckpointException(String message) {
        super(message);
    }
}