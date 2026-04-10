import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();
        int rounds = calculateRounds(side1, side2, side3);
        System.out.println("The athlete needs to complete " + rounds + " rounds to finish 5km.");
        input.close();
    }

    public static int calculateRounds(double s1, double s2, double s3) {
        double perimeter = s1 + s2 + s3;
        double totalDistance = 5000.0;
        return (int) Math.ceil(totalDistance / perimeter);
    }
}
