package R;

public class SequenceCalculator {
    public static void printSequenceAndSum(int n, int m) {
        int min = Math.min(n, m);
        int max = Math.max(n, m);
        int sum = 0;

        for (int i = min; i <= max; i++) {
            System.out.print(i + " ");
            sum += i;
        }
        System.out.println("sum =" + sum);
    }
}