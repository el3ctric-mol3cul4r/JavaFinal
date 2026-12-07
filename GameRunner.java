/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * GameRunner: Main class that displays the story. 
 * I know I could have made another class with all the functions,
 * But I honestly came up with them as I went and ran out of time.
 * @author Charlie Sanchez
 */
public class GameRunner {
    /* -- helper methods and variable declarations here!!!! -- */
    public static Scanner sc = new Scanner(System.in);
    static final int totalPuzzles = 5;
    /* Checkpoint will be used for I/O saving */
    static int checkpoint = 0;
    static final String escapeCode = "73574";
    static String userName;
    /* all input is read as this to check if it is 'quit'. */
    static String input;
    /* tracks whether or not there is a game in progress. */
    static boolean gameInProgress = false;
    /**
     * Creates and displays a 7-minute timer.
     * @author Charlie Sanchez, GPT-6
     * Chat-GPT helped me with the timer that starts and runs during the game. 
     */
    static final int runTime = 7 * 60;
    static long startTime;
    static int remainingTime = runTime;
    /**
     * Displays the timer at every checkpoint/after every game.
     * @author Charlie Sanchez, GPT-6
     * As mentioned, Chat-GPT helped me with the timer.
     */
    public static void displayTimer() {
        int remaining = getRemainingTime();
        long minutes = remaining / 60;
        long seconds = remaining % 60;
        System.out.printf("Time remaining: %02d:%02d%n", minutes, seconds);
    }
    /**
     * Calculates the remaining time, subtracting elapsed time from the saved start time.
     * @returns the amount of remaining time left.
     * @author Charlie Sanchez, GPT-6
     * As mentioned, Chat-GPT helped me with the timer.
     */
    public static int getRemainingTime() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        return Math.max(0, remainingTime - (int) elapsed);
    }
    /**
     * Checks everything the user inputs to see if they quit.
     * If so, their progress is saved. 
     * @returns input (String) - the user's non-quit input.
     * @throws IOException - Used when file is not found or operation fails.
     * @throws InvalidCheckpointException - Used if the user changes their checkpoint to an invalid number.
     * @author Charlie Sanchez
     */
    public static String getInput() {
        /* read in the input from the scanner.
        * this is why getInput is called throughout rather than using the scanner. 
        * So we can check if it is equal to quit. */
        input = sc.nextLine().trim();
        /* check if keyboard input is equal to quit. */
        if (input.equalsIgnoreCase("quit")) {
            /* if the game is in progress, save. if not, don't print this out. */
            if (gameInProgress) {
                System.out.println("Oh. We'll save your progress..");
            }
            try {
                /* call the function to save. */
                saveCurrentProgress();
                System.out.println("Okay, we saved it.");
                /* if it doesn't work, print the error. */
            } catch (IOException | InvalidCheckpointException e) {
                System.out.println("We couldn't save it.");
            }
            /* exit the game after saving. */
            System.exit(0);
        }
        /* if the input is not 'quit', return the input for gameHelper to examine. */
        return input;
    }
    /**
     * Saves the current progress using checkpoint when the game is quit.
     * @throws IOException - Used when file is not found or operation fails.
     * @throws InvalidCheckpointException - Used if the user changes their checkpoint to an invalid number.
     * @author Charlie Sanchez
     */
    public static void saveCurrentProgress()
        throws IOException, InvalidCheckpointException {
        /* update the remaining time to write it to the file.*/
        remainingTime = getRemainingTime();
        /* restart the starting time. */
        startTime = System.currentTimeMillis();
        /* save the username, checkpoint, and remaining time. */
        Checkpoint.saveCheckpoint(userName, checkpoint, remainingTime);
    }
    /* create the array of items given to the user as rewards.
    The name is given and the itemPuzzleLevel is also given. */
    static Items[] rewards = {
        new Items("Bananas", 1),
        new Items("Gun", 2),
        new Items("Knife", 3),
        new Items("Machete", 4),
        new Items("Bone", 5),
    };
    /* this arrayList will hold the items collected */
    static ArrayList<Items> collectedItems = new ArrayList<>();
    /**
     * Loops through the items arrayList and displays them at the end.
     * @author Charlie Sanchez
     */
    public static void displayInventory() {
        System.out.println("Maybe your items can help?");
        for (Items item : collectedItems) {
            System.out.println("\n- " + item.getName());
        }
    }
    /**
     * This asks the user for their username.
     * @author Charlie Sanchez
    */
    public static void getUserName() {
        System.out.println("Enter your username, or type 'quit' to exit: ");
        /* checks whether username = 'quit'. */
        userName = getInput();
    }
    /**
    * This starts the game, the timer, and ends the game if time runs out.
    It adds to the checkpoint count each game, and then the switch case loads
    the next game using this number.
    * @author Charlie Sanchez
    */
    public static void startGame() {
        System.out.println("The escape room starts now!");
        startTime = System.currentTimeMillis();
        gameInProgress = true;
        /* check if the player runs out of time after any puzzle. */
        for (int i = checkpoint; i < totalPuzzles; i++) {
            if (timeIsUp()) {
                gameOver();
                return;
            }
            /* all puzzles are unsolved. */
            boolean solved = false;
            /* this switch case moves through each puzzle,
            the cases are dependent on the checkpoint #. */
            switch(i) {
                case 0: 
                    /* print the beginning of the story. */
                    Story.printIntro();
                    /* create the numberChecker instance */
                    NumberChecker numberChecker = new NumberChecker();
                    /* assigns the solved variable to whatever runPuzzle returns, t or f. */
                    solved = GameHelper.runPuzzle(numberChecker);
                    /* this cycle repeats throughout each puzzle. */
                    break;
                case 1: 
                    Story.printFirstRoomWin();
                    Story.printHangmanPrompt();
                    Hangman hangman = new Hangman();
                    solved = GameHelper.runPuzzle(hangman);
                    break;
                case 2: 
                    Story.printHangmanWin();
                    Story.printLogicGridRoom();
                    LogicGrid logicGrid = new LogicGrid(
                        "Logic Grid",
                        "Match each person with their correct color and pet.");
                    solved = GameHelper.runPuzzle(logicGrid);
                    break;
                case 3: 
                Story.printLogicGridWin();
                Story.printMathRoom();
                    Mathmatics mathematics = new Mathmatics(
                        "Mathematics", 
                        "Correctly solve the questions.");
                    solved = GameHelper.runPuzzle(mathematics);
                    break;
                case 4: 
                    Story.printTrollRiddle();
                    KnightsAndKnaves knaves = new KnightsAndKnaves();
                    solved = GameHelper.runPuzzle(knaves);
                    Story.printTrollWin();
                    break;
                }
            /* if not all the puzzles are solved before time ends, show gameOver(). */
            if (!solved) {
                gameOver();
                /* the game is no longer in progress. */
                gameInProgress = false;
                return;
            }
            /* add one point to the checkpoint count as each puzzle is completed. */
            checkpoint = i + 1;
            try {
                /* save the user's progress at each checkpoint. */
                saveCurrentProgress();
                /* display the remaining time */
                displayTimer();
            } catch (IOException | InvalidCheckpointException e) {
                System.out.println("Could not save your progress...");
            }
            /* add the items to arrayList as more are collected. */
            for (Items item : rewards) {
               /* if the checkpoint matches the level you receive the item at, */
               if (item.getItemPuzzleLevel() == checkpoint) {
                   /* add the item to the list of collected items. */
                    collectedItems.add(item);
                    break;
               } 
            }
        }
        /* if all are completed, prompt for the escape code. */
        enterEscapeCode();
    }
    /**
    * This checks if the timer has run out.
    * @return Boolean - Whether or not it has run out.
    * @author Charlie Sanchez, GPT-6
    * Again, Chat-GPT helped me with the timer.
    */
    public static boolean timeIsUp() {
        return getRemainingTime() <= 0;
    }
    /**
    * This displays if the user has finished all puzzles and time hasn't run out.
    * It allows the user to enter the escape code and verifies it is correct.
    * @author Charlie Sanchez
    */
    public static void enterEscapeCode() {
        System.out.println("\nYou have completed all five puzzles.");
        System.out.println("Enter the five-digit code to escape. ");
        /* display the user's inventory and tell them their items can help. */
        displayInventory();
        /* if time hasn't run out yet, tell them to enter the escape code. */
        while(!timeIsUp()) {
            System.out.println("Escape code: ");
            /* make sure they don't enter 'quit.' */
            String guess = getInput();
            /* if the guess is equal to the escape code, 
            print out the ending and stop the game. */
            if (guess.equals(escapeCode)) {
                Story.printEnding();
                gameInProgress = false;
                return;
            /* if the code is not correct, prompt them to input again. */
            } else {
                System.out.println("Sorry, that is incorrect. Try again.");
            }
        }
        /* if they can't make it, call gameOver(), the bad ending. */
        gameOver();
    }
    /**
    * This simply prints out the gameOver message, which is called if time runs out.
    * ONLY PRINTS OUT AFTER A GAME. DOES NOT PRINT OUT IN THE MIDDLE OF ONE.
    * @author Charlie Sanchez
    */
    public static void gameOver() {
        Story.printOutOfTime();
        gameInProgress = false;
    }
    /**
    * The main method which runs the menu choices.
    * @author Charlie Sanchez
    */
    public static void main(String[] args) {
        System.out.println("Welcome to the Murderous Puzzles Escape Room. What is your name?");
        /* calls the username function */
        getUserName();
        boolean Playing = true; 
        /* turns on the playing variable, which displays the menu. */
        while(Playing) {
            System.out.println("Main menu");
            System.out.println("1. Start New Game");
            System.out.println("2. Continue Game");
            System.out.println("3. Quit Game");
            System.out.print("Choose a menu option: ");
            String menuChoice = getInput();
            switch(menuChoice) {
                case "1": 
                    checkpoint = 0;
                    remainingTime = runTime;
                    collectedItems.clear();
                    startGame();
                    break;
                case "2": 
                    try {
                        checkpoint = Checkpoint.loadCheckpoint(userName);
                        /* restore the remainingTime using checkpoint.*/
                        remainingTime = Checkpoint.loadTimeRemaining(userName);
                        System.out.println("Welcome back, " + userName + "!");
                        System.out.println("Loading checkpoint: " + checkpoint);
                        /* display the saved remaining time. */
                        startTime = System.currentTimeMillis();
                        displayTimer();
                        /* reinstate items */
                        collectedItems.clear();
                        for (Items item : rewards) {
                            if (item.getItemPuzzleLevel() <= checkpoint) {
                                collectedItems.add(item);
                            }
                        }
                        startGame();
                    } catch (IOException e) {
                        System.out.println("Couldn't find your game.");
                    } catch (InvalidCheckpointException e) {
                        System.out.println("Invalid Checkpoint. " + e.getMessage());
                    }
                    break;
                case "3": 
                    System.out.println("Hope to see you sometime soon.");
                    Playing = false;
                    break;
                default:
                    System.out.println("Not an option, try again.");
            }
        }
    }
}

