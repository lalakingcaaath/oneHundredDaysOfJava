package oneHundredDaysChallenge;
import java.util.Scanner;

public class DaySeven {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Countdown timer! Enter a starting number: ");
        int countdownTimer = sc.nextInt();

        while (countdownTimer >= 0) {
            System.out.println(countdownTimer);
            countdownTimer--;
        }

        sc.close();
    }
}
