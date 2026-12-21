package StriverDsaSheet.BasicArray;

import java.util.Arrays;

public class InPlaceArrayReversal_741 {
    public static void reverse(int[] arr, int n) {
        int i = 0, j = n-1;
        while (i < j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++; j--;
        }
    }

    static void main() {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6};
        reverse(arr, 6);
        System.out.println(Arrays.toString(arr));
    }
}
