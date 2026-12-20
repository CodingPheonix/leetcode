package StriverDsaSheet.Maths;

import java.util.Arrays;

public class DivisorsOfNumber_690 {
    public static int[] divisors(int n) {
        int index = 0;
        int[] arr = new int[n];

        for (int i = 1; i <= n; i++){
            if (n % i == 0) {
                arr[index] = i;
                index++;
            }
        }

        return Arrays.copyOf(arr, index);
    }

    static void main() {
        System.out.println(Arrays.toString(divisors(6)));
    }
}
