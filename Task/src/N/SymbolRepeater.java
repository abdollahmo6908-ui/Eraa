package N;
public class SymbolRepeater {

    public static void printSymbolRow(char symbol, int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(symbol);
        }
        System.out.println();
    }
}