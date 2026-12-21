package StriverDsaSheet.BasicArray;

public class CheckIfArrayIsSorted_743 {
    public static boolean arraySortedOrNot(int[] arr, int n) {
        for (int i = 0; i < n-1; i++){
            if (arr[i] > arr[i+1]) return false;
        }
        return true;
    }

    static void main() {
        System.out.println(arraySortedOrNot(new int[]{1, 2, 3, 4, 5}, 5));
    }
}
