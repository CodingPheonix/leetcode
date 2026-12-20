package StriverDsaSheet.Patterns;

public class Pattern21_964 {
    public static void pattern21(int n) {
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                char ch = (j == 0 || j == n-1 || i == 0 || i == n-1) ? '*' : ' ';
                System.out.print(ch);
            }
            System.out.println();
        }
    }

    static void main() {
        pattern21(5);
    }
}
