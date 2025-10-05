import java.util.Random;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        boolean foundInteger = false;
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }
        int userInt =  SafeInput.getRangedInt(input, "Please enter a number in the range", 1, 100);
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userInt) {
                System.out.println("Your integer " + userInt + " showed up at the zero-indexed position " + i + " for the first time in dataPoints.");
                foundInteger = true;
                break;
            }
        }
        if (!foundInteger) {
            System.out.println("Your integer " + userInt + " does not exist in the dataPoints.");
        }

    }
}
