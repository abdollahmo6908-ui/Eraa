package D;

public class Correct {
    private int password ;

    public Correct(int password) {
        this.password = password;
    }
    public void pass(){

        while (true){
            if (password == 1999){
                System.out.println("Correct");
                break;
            }else {
                System.out.println("Wrong");
                break;
            }
        }
    }
}
