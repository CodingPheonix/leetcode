package StriverDsaSheet.Maths;

import static StriverDsaSheet.Maths.PrimeNumber_779.isPrime;

public class CountPrimeNumbers_790 {
    public static int primeUptoN(int n) {
        int count = 0;
        for (int i = 2; i <= n; i++){
            if (isPrime(i)) count++;
        }
        return count;
    }

    static void main() {
        System.out.println(primeUptoN(6));
    }
}
