package oneHundredDaysChallenge;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Day12 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = {"Jecho", "Casey", "Dang", "Manoelle", "Dana", "Fatima"};
        Boolean foundName = false;

        System.out.print("Enter a name: ");
        String findName = sc.nextLine();

        for (int i = 0; i < names.length; i++) {
            if (findName.equals(names[i])) {
                foundName = true;
                break;
            }
        }
        if (foundName) {
            System.out.println("Found it!");
        } else {
            System.out.println("Not in the list");
        }
        sc.close();
    }
}