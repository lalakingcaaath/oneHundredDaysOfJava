package oneHundredDaysChallenge;

public class Day10 {
    public static void main (String[] args) {
        int[] num = {9, 7, 7, 4, 5};
        int sum = num[0] + num[1] + num[2] + num[3] + num[4];

        for (int i = 0; i < 1; i++) {
            sum += num[i];
            double avg = (double) sum / 5;
            System.out.print("Average: " + avg);
        }
    }
}
