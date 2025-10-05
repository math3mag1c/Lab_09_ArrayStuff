import java.util.Scanner;
import java.util.Random;

public class Task6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int matchCtr = 0;
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }
        int userInt =  SafeInput.getRangedInt(input, "Please enter a number in the range", 1, 100);
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userInt) {
                matchCtr++;
            }
        }
        System.out.println("Your integer " + userInt + " showed up " + matchCtr + " time(s) in the array Datapoints.");
    }
}
