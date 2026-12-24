package StriverDsaSheet.BasicString;
import java.util.ArrayList;
import java.util.HashMap;

public class ValidAnagram_52 {
    public static boolean anagramStrings(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character, ArrayList<Integer>> map = new HashMap<>();

        for (int j = 0; j < s.length(); j++) {
            boolean flag = false;

            for (int i = 0; i < t.length(); i++) {
                if (s.charAt(j) == t.charAt(i)) {

                    map.putIfAbsent(s.charAt(j), new ArrayList<>());

                    if (map.get(s.charAt(j)).contains(i))
                        continue;

                    map.get(s.charAt(j)).add(i);
                    flag = true;
                    break;
                }
            }

            if (!flag) return false;
        }

        return true;
    }

    static void main() {
        System.out.println(anagramStrings("anagram", "nagaram"));
    }
}