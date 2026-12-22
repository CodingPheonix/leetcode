package StriverDsaSheet.BasicString;

public class LongestCommonPrefix_79 {
    public static String longestCommonPrefix(String[] str) {
        String chosen = str[0];
        return helper(str, chosen);
    }

    private static String helper (String[] str, String chosen) {
        if (chosen.isEmpty()) return "";

        int i = 1, j = str.length - 1;
        while (i <= j) {
            if (str[i].startsWith(chosen) && str[j].startsWith(chosen)){
                i++; j--;
            } else {
                return helper(str, chosen.substring(0, chosen.length()-1));
            }
        }

        return chosen;
    }

    static void main() {
        System.out.println(longestCommonPrefix(new String[]{"flowers" , "flow" , "fly", "flight" }));
    }
}
