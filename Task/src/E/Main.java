package E;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------- E -----------");
        System.out.println("Enter size of numbers");
        int size = sc.nextInt();
        int [] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter number of index " + (i+1));
            int n = sc.nextInt();
            numbers[i] = n;
        }
        Max max = new Max(size,numbers);
        max.max();
    }
}
