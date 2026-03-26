package k;

public class Divisors {
    private int number ;

    public Divisors(int number) {
        this.number = number;
    }
    public void div(){
        for (int i = 1 ; i<number ; i++){
            if (number % i == 0){
                System.out.println(i);
            }
        }
    }
}
