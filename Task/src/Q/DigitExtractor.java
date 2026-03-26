package Q;

public class DigitExtractor {
    public static void printDigitsReversed(int n) {
        if (n == 0) {
            System.out.println("0");
            return;
        }

        while (n > 0) {
            System.out.print((n % 10) + " ");
            n /= 10;
        }
        System.out.println();
    }
}