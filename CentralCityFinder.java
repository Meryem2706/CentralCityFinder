import java.util.Locale;
import java.util.Scanner;

public class Task4 {

    // formula to calculate distance between two coordinates
    public static double distance(double x1, double y1, double x2, double y2) {
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // noktalı sayıları doğru okuması için
        sc.useLocale(Locale.US);

        System.out.print("Enter the number of cities: ");
        int num = sc.nextInt();

        double[][] coords = new double[num][2];

        // read x and y for each city
        System.out.println("Enter the coordinates of the cities:");
        for (int i = 0; i < num; i++) {
            coords[i][0] = sc.nextDouble(); // x
            coords[i][1] = sc.nextDouble(); // y
        }

        int centralIndex = 0;
        double minDistance = Double.MAX_VALUE;

        // compute sum of distances from each city to all others
        for (int i = 0; i < num; i++) {
            double currentSum = 0;
            for (int j = 0; j < num; j++) {
                if (i != j) {
                    currentSum += distance(coords[i][0], coords[i][1], coords[j][0], coords[j][1]);
                }
            }

            // find the minimum sum
            if (currentSum < minDistance) {
                minDistance = currentSum;
                centralIndex = i;
            }
        }

        System.out.println("The central city is at (" + coords[centralIndex][0] + ", " + coords[centralIndex][1] + ")");
        System.out.printf(Locale.US, "The total distance to all other cities is %.2f\n", minDistance);

        sc.close();
    }
}