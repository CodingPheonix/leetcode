package StriverDsaSheet.Patterns;

public class Pattern10_898 {
    public static void pattern10(int n) {
        for(int i = n; i > 0; i--){
            for (int j = 0; j < n-i+1; j++){
                System.out.print('*');
            }
            System.out.println();
        }
        for (int i = n-1; i > 0; i--){
            for (int j = i; j > 0; j--){
                System.out.print('*');
            }
            System.out.println();
        }
    }
    static void main() {
        pattern10(5);
    }
}
