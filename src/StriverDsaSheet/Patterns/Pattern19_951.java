package StriverDsaSheet.Patterns;

public class Pattern19_951 {
    public static void pattern19(int n) {
        for (int i = 0; i < n; i++){
            for (int j = n-i; j > 0; j--){
                System.out.print('*');
            }

            for (int j = (n*2) - ((n-i)*2); j > 0; j--){
                System.out.print(" ");
            }

            for (int j = n-i; j > 0; j--){
                System.out.print('*');
            }

            System.out.println();
        }

        for (int i = n-1; i >= 0; i--){
            for (int j = 0; j < n-i; j++){
                System.out.print('*');
            }

            for (int j = (n*2) - ((n-i)*2); j > 0; j--){
                System.out.print(" ");
            }

            for (int j = 0; j < n-i; j++){
                System.out.print('*');
            }

            System.out.println();
        }
    }

    static void main() {
        pattern19(5);
    }
}
