import java.util.Scanner;

public class EuclideanLine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double x1 = input.nextDouble(), y1 = input.nextDouble();
        double x2 = input.nextDouble(), y2 = input.nextDouble();

        double dist = findDistance(x1, y1, x2, y2);
        double[] lineParams = findLineEquation(x1, y1, x2, y2);

        System.out.println("Distance: " + dist);
        System.out.println("Line: y = " + lineParams[0] + "x + " + lineParams[1]);
        input.close();
    }

    public static double findDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        double m = (y2 - y1) / (x2 - x1);
        double b = y1 - m * x1;
        return new double[]{m, b};
    }
}
