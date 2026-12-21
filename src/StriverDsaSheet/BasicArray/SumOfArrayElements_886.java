package StriverDsaSheet.BasicArray;

public class SumOfArrayElements_886 {
    public static int sum(int arr[], int n) {
        int sum = 0;
        for (int i = 0; i < n; i++){
            sum += arr[i];
        }
        return sum;
    }

    static void main() {
        System.out.println(sum(new int[]{1,2,3,4,5}, 5));
    }
}
