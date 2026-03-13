package oneHundredDaysChallenge;
import java.util.Scanner;

public class Day8 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("How many times to multiply: ");
        int mul = sc.nextInt();

        for(int i = 1; i <= mul; i++) {
            System.out.println(num + " x " + i  +" = " + num * i);
        }

        sc.close();
    }
}
