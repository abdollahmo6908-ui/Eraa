package M;

public class LuckyChecker {

    public static boolean isLucky(int number) {
        String strNum = String.valueOf(number);

        for (int i = 0; i < strNum.length(); i++) {
            char digit = strNum.charAt(i);
            if (digit != '4' && digit != '7') {
                return false;
            }
        }
        return true;
    }
}