package oneHundredDaysChallenge.extrachallenge;
import java.util.Random;
import java.util.Scanner;

public class Day8 {
    public static void main (String[] args) {
       Random ranInt = new Random();
       Scanner sc = new Scanner(System.in);

        int target = ranInt.nextInt(100) + 1;
        int guess = 0;

        do {
            System.out.print("Guess a number: ");
            guess = sc.nextInt();
            if (guess < target) {
                System.out.println("Too low! Guess again.");
            } else if (guess > target) {
                System.out.println("Too high! Guess again.");
            } else {
                System.out.println("Congrats! You guessed it right,");
            }
        } while (guess != target);
        sc.close();
    }

}
