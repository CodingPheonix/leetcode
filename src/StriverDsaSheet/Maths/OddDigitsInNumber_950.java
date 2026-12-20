package StriverDsaSheet.Maths;

public class OddDigitsInNumber_950 {
    public static int countOddDigit(int n) {
        return helper(n, 0);
    }

    public static int helper(int n, int count){
        if (n == 0) return count;
        if ((n%10) % 2 == 0) count+=1;
        return helper(n/10, count);
    }

    static void main() {
        System.out.println(countOddDigit(25876543));
    }
}
