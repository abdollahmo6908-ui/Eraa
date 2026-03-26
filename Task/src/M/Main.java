package M;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        boolean found = false;
        for (int i = a; i <= b; i++) {
            if (LuckyChecker.isLucky(i)) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("-1");
        }

        sc.close();
    }
}