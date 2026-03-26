package k;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Divisors divisors = new Divisors(n);
        divisors.div();
    }
}
