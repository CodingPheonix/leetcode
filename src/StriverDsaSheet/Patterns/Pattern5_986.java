package StriverDsaSheet.Patterns;

public class Pattern5_986 {
    public static void pattern5(int n) {
        for(int i = n; i > 0; i--){
            for (int j = 0; j < i; j++){
                System.out.print('*');
            }
            System.out.println();
        }
    }

    static void main() {
        pattern5(5);
    }
}
