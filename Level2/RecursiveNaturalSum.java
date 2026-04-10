import java.util.Scanner;

public class RecursiveNaturalSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        if (n > 0) {
            int recSum = findSumRecursive(n);
            int formulaSum = findSumFormula(n);
            System.out.println("Recursive Sum: " + recSum);
            System.out.println("Formula Sum: " + formulaSum);
            System.out.println("Match: " + (recSum == formulaSum));
        }
        input.close();
    }

    public static int findSumRecursive(int n) {
        if (n == 0) {
            return 0;
        }
        return n + findSumRecursive(n - 1);
    }

    public static int findSumFormula(int n) {
        return n * (n + 1) / 2;
    }
}
