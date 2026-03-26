package N;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char symbol = sc.next().charAt(0);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            SymbolRepeater.printSymbolRow(symbol, x);
        }

        sc.close();
    }
}