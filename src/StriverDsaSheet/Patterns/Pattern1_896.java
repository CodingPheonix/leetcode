package StriverDsaSheet.Patterns;

public class Pattern1_896 {
    public static void pattern1(int n) {
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.print('*');
            }
            System.out.println();
        }
    }
    static void main() {
        pattern1(4);
    }
}
