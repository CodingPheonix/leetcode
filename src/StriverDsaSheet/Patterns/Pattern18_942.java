package StriverDsaSheet.Patterns;

public class Pattern18_942 {
    public static void pattern18(int n) {
        char ch = (char) ('A' + n-1);
        for (char c = ch; c >= 'A'; c--){
            for (char cha = c; cha <= ch; cha++){
                System.out.print(cha);
            }
            System.out.println();
        }
    }

    static void main() {
        pattern18(5);
    }
}
