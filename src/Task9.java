import java.util.Random;

public class Task9 {
    public static double getAverage(int[] dataPoints) {
        int arrayLen =  dataPoints.length;
        double totalSum = 0;
        double average;
        for (int i = 0; i < arrayLen; i++) {
            totalSum += dataPoints[i];
        }
        average = totalSum / arrayLen;
        return average;
    }
    public static void main(String[] args) {
        Random rand = new Random();
        int[] dataPoints = new int[100];
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        System.out.println("The average of dataPoints is " + getAverage(dataPoints));
    }
}
