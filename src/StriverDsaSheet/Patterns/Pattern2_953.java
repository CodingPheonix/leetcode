package StriverDsaSheet.Patterns;

public class Pattern2_953 {
    public static void pattern2(int n) {
        for(int i = 0; i <= n; i++){
            for(int j = 0; j < i; j++){
                System.out.print('*');
            }
            System.out.println();
        }
    }
    static void main() {
        pattern2(4);
    }
}
