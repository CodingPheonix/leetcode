package StriverDsaSheet.Patterns;

public class Pattern8_1006 {
    public static void pattern8(int n) {
        for(int i = 0; i < n; i++){
            for (int j = 0; j < i; j++){
                System.out.print(' ');
            }
            for (int k = (n-i) + (n-i-1); k > 0 ; k--){
                System.out.print('*');
            }
            System.out.println();
        }
    }

    static void main() {
        pattern8(5);
    }
}
