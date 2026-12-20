package StriverDsaSheet.Maths;

public class Factorial_908 {
    public static int factorial(int n) {
        if (n == 0) return 1;

        return helper(n, 1);
    }

    private static int helper(int n, int pdt){
        if (n == 0) return pdt;
        pdt *= n;
        return helper(n-1, pdt);
    }

    static void main() {
        System.out.println(factorial(5));
    }
}
