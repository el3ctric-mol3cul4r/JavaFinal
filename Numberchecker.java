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

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class NumberChecker extends Puzzle {
    private final String fourDigitNumber;

    public NumberChecker() {
        super("Number Checker", "Guess the randomly generated 4-digit number.");

        Random random = new Random();
        fourDigitNumber = Integer.toString(random.nextInt(9000) + 1000);
    }

    /**
     * Checks the numbers in a wordle-style game.
     * @author GPT-6
     * Chat-GPT helped improve the original function.
     */
    @Override
    public Boolean checkAnswer(String answer) {

        if (answer == null) {
            return false;
        }

        String guess = answer.trim();

        if (!guess.matches("\\d{4}")) {
            System.out.println("Please enter a four-digit number.");
            return false;
        }

        if (guess.equals(fourDigitNumber)) {
            solved = true;
            System.out.println("Congratulations! You guessed the number!");
            return true;
        }

        // Wordle-style feedback
        StringBuilder remainingDigits =
            new StringBuilder(fourDigitNumber);

        // Remove digits already in the correct position
        for (int i = 0; i < 4; i++) {
            if (guess.charAt(i) == fourDigitNumber.charAt(i)) {
                remainingDigits.setCharAt(i, ' ');
            }
        }

        // Display feedback
        for (int i = 0; i < 4; i++) {

            char guessedDigit = guess.charAt(i);

            if (guessedDigit == fourDigitNumber.charAt(i)) {

                System.out.print("[" + guessedDigit + "] ");

            } else {

                int matchingIndex =
                    remainingDigits.indexOf(
                        String.valueOf(guessedDigit)
                    );

                if (matchingIndex >= 0) {
                    System.out.print("(" + guessedDigit + ") ");
                    remainingDigits.setCharAt(matchingIndex, ' ');
                } else {
                    System.out.print(guessedDigit + " ");
                }
            }
        }

        System.out.println();

        return false;
    }

    public static void main(String[] args) {
        GameRunner.main(args);
    }

    public static void play(String userName, Scanner scanner) throws IOException {
        /* In this puzzle, the user must guess a randomly generated 4-digit number.
        After every guess, the user will be told if the number is in the correct place, correct in the wrong position, or incorrect.
        After they guess the number, they will be congratulated and shown their attempt count.
        Once the game is complete, the user will be taken back to GameRunner to attempt the next puzzle. */
        Random random = new Random();
        int fourDigitNumber = random.nextInt(9000) + 1000; // Generate a random 4-digit number
        String fourDigitString = Integer.toString(fourDigitNumber);
        String userGuess = "";
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a random 4-digit number. For every guess, I will tell you if the number\nis either in the correct position or in the number at all, similar to wordle.\nIf the number is in the correct position, it will be shown in brackets [ ]. If the number is correct but in the wrong position, it will be shown in parentheses ( ). Otherwise, it will be shown as a regular digit. \nGood Luck!");
        System.out.println("Try to guess it!");

        while (!userGuess.equals(fourDigitString)) {
            System.out.print("Enter your guess (4-digit number): ");
            userGuess = scanner.nextLine();
            attempts++;

            StringBuilder remainingDigits = new StringBuilder(fourDigitString);
            for (int i = 0; i < 4; i++) {
                if (userGuess.charAt(i) == fourDigitString.charAt(i)) {
                    remainingDigits.setCharAt(i, ' ');
                }
            }

            for (int i = 0; i < 4; i++) {
                char guessedDigit = userGuess.charAt(i);
                if (guessedDigit == fourDigitString.charAt(i)) {
                    System.out.print("[" + guessedDigit + "] "); // Correct number in the correct position
                } else {
                    int matchingIndex = remainingDigits.indexOf(String.valueOf(guessedDigit));
                    if (matchingIndex >= 0) {
                        System.out.print("(" + guessedDigit + ") "); // Correct number in the wrong position
                        remainingDigits.setCharAt(matchingIndex, ' ');
                    } else {
                        System.out.print(guessedDigit + " "); // Incorrect number
                    }
                }
            }
        }
        System.out.println("\nCongratulations! You've guessed the number " + fourDigitString + " in " + attempts + " attempts.");
        Checkpoint.saveProgress(userName, 1);
        System.out.println("Saved progress for " + userName + ".");
    }
}