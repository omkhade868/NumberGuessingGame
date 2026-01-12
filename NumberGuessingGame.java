import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        // Step 1: Create objects
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // Step 2: Generate random number
        int randomNumber = rand.nextInt(100) + 1;

        // Step 3: Initialize variables
        int userGuess;
        int attemptCount = 0;

        // Step 4: Display message
        System.out.println("Number Guessing Game");
        System.out.println("Guess a number between 1 and 100");

        // Step 5: Loop until correct guess
        do {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attemptCount++;

            if (userGuess > randomNumber) {
                System.out.println("Too High");
            } 
            else if (userGuess < randomNumber) {
                System.out.println("Too Low");
            } 
            else {
                System.out.println("Correct Guess!");
                System.out.println("Total Attempts: " + attemptCount);
            }

        } while (userGuess != randomNumber);

        // Step 6: Close scanner
        sc.close();
    }
}
