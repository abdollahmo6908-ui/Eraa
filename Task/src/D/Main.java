package D;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------ D ------------");
        System.out.println("Enter password");
        int password = sc.nextInt();
        Correct  correct = new Correct(password);
        correct.pass();
    }
}
