
import java.util.Random;

public class GuessGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int num = rand.nextInt(10) + 1; // random number 1-10

        System.out.println("Random number is: " + num); // just to show for quick testing

        for (int guess = 1; guess <= 10; guess++) {
            if (guess == num) {
                System.out.println("Guess " + guess + " is correct!");
            } else {
                System.out.println("Guess " + guess + " is wrong.");
            }
        }
    }
}
