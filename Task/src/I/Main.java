package I;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        Palindrome palindrome = new Palindrome(number);
        palindrome.reverse();
    }
}
