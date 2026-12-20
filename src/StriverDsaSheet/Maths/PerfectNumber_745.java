package StriverDsaSheet.Maths;

public class PerfectNumber_745 {
    public static boolean isPerfect(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++){
            if (n % i == 0) sum+=i;
        }
        return n == sum;
    }

    static void main() {
        System.out.println(isPerfect(6));
        System.out.println(isPerfect(4));
    }
}
