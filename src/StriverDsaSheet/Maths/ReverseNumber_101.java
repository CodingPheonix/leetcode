package StriverDsaSheet.Maths;

public class ReverseNumber_101 {
    public static int reverseNumber(int n) {
        return helper(n, 0);
    }

    private static int helper(int n, int num){
        if (n == 0) return num;

        int digit = n % 10;
        num = num * 10 + digit;
        return helper(n/10, num);
    }

    static void main() {
        System.out.println(reverseNumber(10));
    }
}
