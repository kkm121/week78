import java.util.Arrays;

public class NumberCheckerUtility {
    public static int countDigits(int n) {
        return String.valueOf(Math.abs(n)).length();
    }

    public static int[] getDigits(int n) {
        String s = String.valueOf(Math.abs(n));
        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            digits[i] = Character.getNumericValue(s.charAt(i));
        }
        return digits;
    }

    public static boolean isDuckNumber(int n) {
        String s = String.valueOf(n);
        if (s.charAt(0) == '0') {
            return false;
        }
        return s.contains("0");
    }

    public static boolean isArmstrongNumber(int n) {
        int[] digits = getDigits(n);
        int p = digits.length;
        int sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, p);
        }
        return sum == n;
    }

    public static int[] findLargestAndSecondLargest(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x != first) {
                second = x;
            }
        }
        return new int[]{first, second};
    }

    public static int[] findSmallestAndSecondSmallest(int[] arr) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int x : arr) {
            if (x < first) {
                second = first;
                first = x;
            } else if (x < second && x != first) {
                second = x;
            }
        }
        return new int[]{first, second};
    }

    public static int sumDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += d;
        }
        return sum;
    }

    public static int sumSquaresDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(int n) {
        int sum = sumDigits(getDigits(n));
        return n % sum == 0;
    }

    public static int[][] findFrequency(int n) {
        int[] digits = getDigits(n);
        int[] freq = new int[10];
        for (int d : digits) {
            freq[d]++;
        }
        int count = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                count++;
            }
        }
        int[][] result = new int[count][2];
        int index = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                result[index][0] = i;
                result[index][1] = freq[i];
                index++;
            }
        }
        return result;
    }

    public static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    public static boolean compareArrays(int[] a1, int[] a2) {
        return Arrays.equals(a1, a2);
    }

    public static boolean isPalindrome(int n) {
        int[] digits = getDigits(n);
        return compareArrays(digits, reverseArray(digits));
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNeonNumber(int n) {
        int square = n * n;
        return sumDigits(getDigits(square)) == n;
    }

    public static boolean isSpyNumber(int n) {
        int[] digits = getDigits(n);
        int sum = 0, prod = 1;
        for (int d : digits) {
            sum += d;
            prod *= d;
        }
        return sum == prod;
    }

    public static boolean isAutomorphicNumber(int n) {
        int square = n * n;
        return String.valueOf(square).endsWith(String.valueOf(n));
    }

    public static boolean isBuzzNumber(int n) {
        return n % 7 == 0 || n % 10 == 7;
    }

    public static int sumDivisors(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static boolean isPerfectNumber(int n) {
        return sumDivisors(n) == n;
    }

    public static boolean isAbundantNumber(int n) {
        return sumDivisors(n) > n;
    }

    public static boolean isDeficientNumber(int n) {
        return sumDivisors(n) < n;
    }

    public static boolean isStrongNumber(int n) {
        int[] digits = getDigits(n);
        int sum = 0;
        for (int d : digits) {
            int fact = 1;
            for (int i = 1; i <= d; i++) {
                fact *= i;
            }
            sum += fact;
        }
        return sum == n;
    }

    public static int[] findFactors(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        int[] factors = new int[count];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                factors[idx++] = i;
            }
        }
        return factors;
    }

    public static void main(String[] args) {
        int num = 153;
        System.out.println(num + " is Armstrong? " + isArmstrongNumber(num));
        System.out.println(num + " is Palindrome? " + isPalindrome(num));
        System.out.println("28 is Perfect? " + isPerfectNumber(28));
    }
}
