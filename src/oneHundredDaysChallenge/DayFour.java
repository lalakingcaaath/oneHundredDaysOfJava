package oneHundredDaysChallenge;
import java.util.Scanner;

public class DayFour {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Access Granted.");
        } else if (age <= 0) {
            System.out.println("Invalid age!");
        } else {
            System.out.println("Access Denied.");
        }

        sc.close();
    }
}
