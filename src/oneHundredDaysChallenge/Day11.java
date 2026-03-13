package oneHundredDaysChallenge;

public class Day11 {
    public static void main (String[] args) {
        int[] ranArr = {1, 2, 3, 4, 5, 6, 7, 8};
        int max = ranArr[0];

        for (int i = 0; i < ranArr.length; i++) {
            if (ranArr[i] > max) {
                max = ranArr[i];
            }
        }
        System.out.println("Largest number: " + max);
    }
}
