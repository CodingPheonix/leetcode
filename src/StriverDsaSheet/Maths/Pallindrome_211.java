package StriverDsaSheet.Maths;

public class Pallindrome_211 {
    public static boolean isPalindrome(int n) {
        return n == helper(n, 0);
    }

    private static int helper(int n, int num){
        if (n == 0) return num;

        int digit = n % 10;
        num = num * 10 + digit;
        return helper(n/10, num);
    }

    static void main() {
        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome(122));
    }
}
