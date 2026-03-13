package oneHundredDaysChallenge.extrachallenge;
import java.util.Scanner;

public class ExtraChallenge2 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Size of multiplication table: ");
        int tab = sc.nextInt();

        for (int i = 1; i <= tab; i++) {
            int result = num * i;
            System.out.println(num + "x" + i + "=" + result);
        }

        sc.close();
    }
}
