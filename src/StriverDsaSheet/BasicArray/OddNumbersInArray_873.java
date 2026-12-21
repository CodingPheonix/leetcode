package StriverDsaSheet.BasicArray;

public class OddNumbersInArray_873 {
    public static int countOdd(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++){
            if (arr[i] % 2 != 0) sum += 1;
        }
        return sum;
    }

    static void main() {
        System.out.println(countOdd(new int[]{1,2,3,4,5}, 5));
    }
}
