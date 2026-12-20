package StriverDsaSheet.Maths;

public class LargestDigitInNumber_957 {
    public static int largestDigit(int n) {
        return helper(n, 0);
    }

    private static int helper(int n, int max){
        if (n == 0) return max;

        int digit = n % 10;
        max = Math.max(digit, max);

        return helper(n/10, max);
    }

    static void main() {
        System.out.println(largestDigit(2345432));
    }
}
