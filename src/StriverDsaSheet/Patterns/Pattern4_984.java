package StriverDsaSheet.Patterns;

public class Pattern4_984 {
    public static void pattern4(int n) {
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }

    static void main() {
        pattern4(5);
    }
}
