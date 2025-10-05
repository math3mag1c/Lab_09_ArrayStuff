import java.util.Random;

public class Task4 {
    public static void main(String[] args) {
        Random rand = new Random();
        double runningTotal = 0;
        double average;
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++){
            dataPoints[i] = rand.nextInt(100) + 1;
            runningTotal += dataPoints[i];
        }
        average = runningTotal / dataPoints.length;
        System.out.println("The sum of the data in dataPoints is " + runningTotal + ".");
        System.out.println("The integer average of dataPoints is " + average + ".");
    }
}
