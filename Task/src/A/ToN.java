package A;

public class ToN {
    private int number ;

    public ToN(int number) {
        this.number = number;
    }

    public void toNumber(){
        for (int i = 1; i <= number; i++) {
            System.out.println(i);
        }
    }
}
