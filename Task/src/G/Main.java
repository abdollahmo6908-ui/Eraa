package G;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------- G ---------------");
        System.out.println("Enter Number of numbers");
        int size = sc.nextInt();
        int [] arrOfNumber = new int[size];
        for (int i = 0; i < size; i++) {
            arrOfNumber[i] = sc.nextInt();
        }
        Factorial factorial = new Factorial(size,arrOfNumber);
        factorial.operation();

    }
}
