package StriverDsaSheet.BasicString;

public class Pallindrome_895 {
    public static boolean palindromeCheck(String s) {
        int i = 0, j = s.length() - 1;

        while (i < j){
            if (s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }

    // just in case it is needed in other solutions
    public static String reverseString(String str){
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--){
            reverse = reverse + str.charAt(i);
        }
        return reverse;
    }

    static void main() {
        System.out.println(palindromeCheck("madam"));
    }
}
