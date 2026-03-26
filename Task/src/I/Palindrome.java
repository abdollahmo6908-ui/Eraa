package I;

public class Palindrome {
    private int number;
    private int reverse = 0;

    public Palindrome(int number) {
        this.number = number;
    }

    public void reverse() {
        int temp = this.number;

        while (temp > 0) {
            int lastDigit = temp % 10;
            reverse = (reverse * 10) + lastDigit;
            temp = temp / 10;
        }

        System.out.println(reverse);

        if (this.number == reverse) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}