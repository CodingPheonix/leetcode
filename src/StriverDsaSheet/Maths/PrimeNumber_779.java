package StriverDsaSheet.Maths;

public class PrimeNumber_779 {
    public static boolean isPrime(int n) {
        for (int i = 1; i <= n; i++){
            if (n % i == 0 && (i != 1 && i != n)) return false;
        }
        return true;
    }

    static void main() {
        System.out.println(isPrime(2));
        System.out.println(isPrime(4));
    }
}
