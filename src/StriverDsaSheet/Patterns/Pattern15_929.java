package StriverDsaSheet.Patterns;

public class Pattern15_929 {
    public static void pattern15(int n) {
        for (int i = n; i >= 1; i--){
            char ch = 'A';
            for (int j = 1; j <= i; j++){
                System.out.print(ch++);
            }
            System.out.println();
        }
    }

    static void main() {
        pattern15(5);
    }
}
