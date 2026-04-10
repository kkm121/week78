import java.util.Scanner;

public class ArrayNumberStats {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        for (int i = 0; i < 5; i++) {
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (isPositive(numbers[i])) {
                if (isEven(numbers[i])) {
                    System.out.println(numbers[i] + " is positive and even");
                } else {
                    System.out.println(numbers[i] + " is positive and odd");
                }
            } else {
                System.out.println(numbers[i] + " is negative");
            }
        }

        int comparison = compare(numbers[0], numbers[4]);
        if (comparison == 1) {
            System.out.println("First > Last");
        } else if (comparison == 0) {
            System.out.println("First == Last");
        } else {
            System.out.println("First < Last");
        }

        input.close();
    }

    public static boolean isPositive(int n) {
        return n >= 0;
    }

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static int compare(int n1, int n2) {
        if (n1 > n2) {
            return 1;
        }
        if (n1 == n2) {
            return 0;
        }
        return -1;
    }
}
