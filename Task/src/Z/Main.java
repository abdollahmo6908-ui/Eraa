package Z;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int k = sc.nextInt();
            int s = sc.nextInt();

            System.out.println(Solution.countTriplets(k, s));
        }

        sc.close();
    }
}