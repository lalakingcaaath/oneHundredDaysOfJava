package oneHundredDaysChallenge;
import java.util.Scanner;

public class DayThree {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String a = sc.nextLine();

        System.out.println("Hello " + a + ". Please input two numbers");

        System.out.print("Enter a number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter another number: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;

        System.out.println("The sum of both numbers is " + sum);
        sc.close();
    }
}
