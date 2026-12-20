package StriverDsaSheet.Patterns;

public class Pattern14_920 {
    public static void pattern14(int n){
        for (int i = 1; i <= n; i++){
            char ch = 'A';
            for (int j = 1; j <= i; j++){
                System.out.print(ch++);
            }
            System.out.println();
        }
    }

    static void main() {
        pattern14(5);
    }
}
