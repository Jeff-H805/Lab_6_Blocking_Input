import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        int randomNumber = rand.nextInt(10) + 1; // Generates 1–10 inclusive
        int guess = 0;
        boolean validGuess = false;
        String trash = "";

        // Input validation loop
        do {
            System.out.print("Guess a number between 1 and 10: ");
            if (in.hasNextInt()) {
                guess = in.nextInt();
                in.nextLine(); // clear buffer
                if (guess >= 1 && guess <= 10) {
                    validGuess = true;
                } else {
                    System.out.println("Your guess must be between 1 and 10. Try again.");
                }
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash + ". Please enter a whole number between 1 and 10.");
            }
        } while (!validGuess);

        // Reveal and compare
        System.out.println("The number was: " + randomNumber);
        if (guess < randomNumber) {
            System.out.println("Your guess was too low.");
        } else if (guess > randomNumber) {
            System.out.println("Your guess was too high.");
        } else {
            System.out.println("Your guess is correct! Great guess.");
        }
    }
}
