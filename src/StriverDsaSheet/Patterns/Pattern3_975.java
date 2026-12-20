package StriverDsaSheet.Patterns;

public class Pattern3_975 {
    public static void pattern3(int n) {
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void main() {
        pattern3(5);
    }
}
