import java.util.Random;

public class Task8 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] dataPoints = new int[100];
        int min = 101;
        int max = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value in this array is " + min + " and the maximum value in this array is " + max + ".");
    }
}
