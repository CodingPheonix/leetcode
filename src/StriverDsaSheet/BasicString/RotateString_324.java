package StriverDsaSheet.BasicString;

public class RotateString_324 {
    public static boolean rotateString(String s, String goal) {
        if (s.equals(goal)) return true;
        if (s.length() != goal.length()) return false;

        return helper(s.substring(1) + s.charAt(0), goal, s);
    }

    private static boolean helper(String s, String goal, String str){
        if (s.equals(str)) return false;
        if (s.equals(goal)) return true;

        return helper(s.substring(1) + s.charAt(0), goal, str);
    }

    static void main() {
        System.out.println(rotateString("abcde", "cdeab"));
        System.out.println(rotateString("abcde", "adeac"));
    }
}
