package R;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (!sc.hasNextInt()) break;
            int m = sc.nextInt();

            if (n <= 0 || m <= 0) {
                break;
            }

            SequenceCalculator.printSequenceAndSum(n, m);
        }
        sc.close();
    }
}