package project;

import java.util.Random;
import java.util.Scanner;

public abstract class BaseGame implements Game{

    protected Random random = new Random();
    protected Scanner scan = new Scanner(System.in);
    protected int attempts = 0;

    // Each difficulty defines:
    protected abstract int getMaxNumber();
    protected abstract int getBaseScore();

    // Main play method
    @Override
    public int play() {
        attempts = 0;

        int max = getMaxNumber();
        System.out.println("Guess a number between 1 and " + max);

        int secret = random.nextInt(max) + 1;

        while (true) {
            System.out.print("Your guess: ");

            int guess;

            // Validate that input is an integer
            if (!scan.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                scan.next(); // consume invalid input
                continue;
            }

            guess = scan.nextInt();

            // Check if guess is within range
            if (guess < 1 || guess > max) {
                System.out.println("Invalid input! Number must be between 1 and " + max);
                continue; // don't count as attempt
            }

            attempts++; // valid attempt

            if (guess == secret) {
                System.out.println("Correct! Attempts: " + attempts);
                break;
            } else if (guess > secret) {
                System.out.println("Lower");
            } else {
                System.out.println("Higher");
            }
        }

        return calcScore(getBaseScore());
    }

    // Calculate score based on attempts
    @Override
    public int calcScore(int base) {
        int score = base - (attempts * 5);
        return Math.max(score, 10);
    }
}
