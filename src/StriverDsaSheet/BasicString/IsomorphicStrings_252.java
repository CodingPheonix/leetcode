package StriverDsaSheet.BasicString;

import java.util.HashMap;
import java.util.Set;

public class IsomorphicStrings_252 {
    public static boolean isomorphicString(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character, Character> match = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            if (match.containsKey(s.charAt(i))){
                if (match.get(s.charAt(i)) != t.charAt(i)) return false;
            }
            else if (match.containsValue(t.charAt(i))) return false;
            else {
                match.put(s.charAt(i), t.charAt(i));
            }
        }

        return true;
    }

    static void main() {
        System.out.println(isomorphicString("egg", "add"));
        System.out.println(isomorphicString("apple", "bbnbm"));
        System.out.println(isomorphicString("paper", "title"));
        System.out.println(isomorphicString("ab", "aa"));
    }
}
