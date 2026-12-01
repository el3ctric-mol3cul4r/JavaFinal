// NOTE FOR LATER: IF YOU WANT TO CALL THE NUMBER CHECKER PUZZLE, YOU CAN CALL IT LIKE THIS: Numberchecker.main();
// also if any problems happen check sc.close() at the bottom it might be causing problems with the scanner in GameRunner.java. If so, just comment it out and it should work fine.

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

import java.util.Random;
import java.util.Scanner;

public class Numberchecker {
    public static void main(String[] args) {
        /* In this puzzle, the user must guess a randomly generated 4-digit number.
        After every guess, the user will be told if the number is higher or lower.
        After they guess the number, they will be congratulated and shown their attempt count.
        Once teh game is complete, the user will be taken back to GameRunner to attempt the next puzzle. */
        Random random = new Random();
        int fourDigitNumber = random.nextInt(9000) + 1000; // Generate a random 4-digit number
        Scanner scanner = new Scanner(System.in);
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have selected a random 4-digit number. For every guess, I will tell you if the number is higher or lower. Try to guess it!");

        while (userGuess != fourDigitNumber) {
            System.out.print("Enter your guess (4-digit number): ");
            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < fourDigitNumber) {
                System.out.println("The number is higher than your guess.");
            } else if (userGuess > fourDigitNumber) {
                System.out.println("The number is lower than your guess.");
            } else {
                System.out.println("Congratulations! You've guessed the number " + fourDigitNumber + " in " + attempts + " attempts.");
            }
        }
        scanner.close();
    }
}