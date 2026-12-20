package StriverDsaSheet.Maths;

public class GCD_693 {
    public static int GCD(int n1, int n2) {
        int max = Math.max(n1, n2);
        for (int i = max; i >= 1; i--){
            if (n1 % i == 0 && n2 % i == 0) return i;
        }
        return -1;
    }

    static void main() {
        System.out.println(GCD(4, 6));
    }
}
