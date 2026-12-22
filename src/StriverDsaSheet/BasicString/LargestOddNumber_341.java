package StriverDsaSheet.BasicString;

public class LargestOddNumber_341 {
    public static String largeOddNum(String s) {
        int i = 0, j = s.length() - 1;

        // First remove leading 0s
        while (i <= j && s.charAt(i) == '0') i++;

        // find the largest odd number
        while (j >= i &&((int) s.charAt(j)) % 2 == 0) j--;

        // return
        if (i > j) return "";
        return s.substring(i, j+1);
    }

    static void main() {
        System.out.println(largeOddNum("0"));
    }
}
