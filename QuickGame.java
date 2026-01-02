import java.util.Random;

public class QuickGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int num = rand.nextInt(10) + 1; // random number 1-10

        System.out.println("Random number is: " + num);

        for (int guess = 1; guess <= 10; guess++) {
            if (guess == num) {
                System.out.println("Guess " + guess + " is correct!");
            } else {
                System.out.println("Guess " + guess + " is wrong.");
            }
        }
    }
}
