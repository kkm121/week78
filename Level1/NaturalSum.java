import java.util.Scanner;

public class NaturalSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int sum = findSum(n);
        System.out.println("The sum of " + n + " natural numbers is " + sum);
        input.close();
    }

    public static int findSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}
