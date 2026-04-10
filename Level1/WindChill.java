import java.util.Scanner;

public class WindChill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double temperature = input.nextDouble();
        double windSpeed = input.nextDouble();
        double windChill = calculateWindChill(temperature, windSpeed);
        System.out.println("Wind Chill: " + windChill);
        input.close();
    }

    public static double calculateWindChill(double t, double v) {
        return 35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16);
    }
}
