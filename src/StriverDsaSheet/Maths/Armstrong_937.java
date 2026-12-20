package StriverDsaSheet.Maths;

public class Armstrong_937 {
    public static boolean isArmstrong(int n) {
        int count = countDigits(n, 0);
        return n == helper(n, 0, count);
    }

    private static int countDigits(int n, int sum){
        if (n == 0) return sum;
        return countDigits(n/10, ++sum);
    }

    private static int helper(int n, int sum, int count){
        if (n == 0) return sum;

        int digit = n % 10;
        sum = sum + (int) Math.pow(digit, count);
        return helper(n/10, sum, count);
    }

    static void main() {
        System.out.println(isArmstrong(153));
        System.out.println(isArmstrong(154));
    }
}
