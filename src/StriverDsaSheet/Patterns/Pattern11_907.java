package StriverDsaSheet.Patterns;

public class Pattern11_907 {
    public static void pattern11(int n) {
        for (int i = 1; i <= n; i++){
            int current = i % 2 != 0 ? 1 : 0;
            for (int j = 1; j <=i; j++){
                System.out.print(current);
                current = current == 0 ? 1 : 0;
            }
            System.out.println();
        }
    }

    static void main() {
        pattern11(5);
    }
}
