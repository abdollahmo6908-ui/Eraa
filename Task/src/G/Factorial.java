package G;

public class Factorial {
    private int size ;
    private int [] numbers;
    public Factorial(int size, int[] numbers) {
        this.size = size;
        this.numbers = numbers;
    }
    public void operation() {
        for (int i = 0; i < numbers.length; i++) {
        int result = 1;
            int n = numbers[i];
            for (int j = 1; j <= n; j++) {
                result *=j;
            }
            System.out.println(result);
        }

    }
}
