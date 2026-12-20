package StriverDsaSheet.Maths;

public class CountAllDigits_781 {
    public static int countDigit(int n) {
        if (n == 0) return 1;
        return helper(n, 0);
    }

    public static int helper(int n, int count){
        if (n == 0) return count;
        count+=1;
        return helper(n/10, count);
    }

    static void main() {
        System.out.println(countDigit(109874320));
    }
}
