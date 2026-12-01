package m2.l8;

public class Main3 {
    static void main() {
        System.out.println("Factorial of 5: " + factorialLoop(5));
        System.out.println("Factorial of 5: " + factorialRecursive(5));
    }

    private static int factorialLoop(final int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /*
    5 * factorialRecursive(5 - 1)
    4 * factorialRecursive(4 - 1)
    3 * factorialRecursive(3 - 1)
    2 * factorialRecursive(2 - 1)
    1 * factorialRecursive(1 - 1)
    1
     */
    private static int factorialRecursive(final int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

}
