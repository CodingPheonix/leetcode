package StriverDsaSheet.Patterns;

public class Pattern7_997 {
    public static void pattern7(int n) {
        for(int i = 1; i <= n; i++){
            for (int j = n-1; j >= i; j--){
                System.out.print(' ');
            }
            for (int k = i + (i-1); k > 0; k--){
                System.out.print('*');
            }
            System.out.println();
        }
    }

    static void main() {
        pattern7(5);
    }
}
