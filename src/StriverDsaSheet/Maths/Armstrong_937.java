package StriverDsaSheet.Maths;

public class Armstrong_937 {
    public static boolean isArmstrong(int n) {
        return n == helper(n, 0);
    }

    private static int helper(int n, int sum){
        if (n == 0) return sum;

        int digit = n % 10;
        sum = sum + (digit * digit * digit);
        return helper(n/10, sum);
    }

    static void main() {
        System.out.println(isArmstrong(153));
        System.out.println(isArmstrong(154));
    }
}
