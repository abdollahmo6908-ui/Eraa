package E;

public class Max {
    private int size;
    private int [] numbers ;
    public Max(int size , int [] numbers ) {
        this.size = size;
        this.numbers= numbers;
    }
    public void max(){
        int maxNumber = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > maxNumber){
                maxNumber=numbers[i];

            }
        }
        System.out.println(maxNumber);
    }
}
