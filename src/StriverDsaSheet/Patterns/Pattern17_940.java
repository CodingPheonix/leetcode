package StriverDsaSheet.Patterns;

public class Pattern17_940 {
    public static void pattern17(int n) {
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }

            char ch = 'A';

            for (int j = 0; j < i; j++){
                System.out.print(ch++);
            }

            ch-=2;

            for (int j = i-1; j > 0; j--){
                System.out.print(ch--);
            }

            System.out.println();
        }
    }

    static void main() {
        pattern17(5);
    }
}
