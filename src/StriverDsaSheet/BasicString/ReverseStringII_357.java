package StriverDsaSheet.BasicString;

import java.util.ArrayList;
import java.util.List;

public class ReverseStringII_357 {
    public static void reverseString(List<Character> s) {
        int i = 0, j = s.size() - 1;

        while (i < j){
            Character temp = s.get(i);
            s.set(i, s.get(j));
            s.set(j, temp);

            i++; j--;
        }
    }

    static void main() {
        List<Character> str = new ArrayList<>();
        str.add('h');
        str.add('e');
        str.add('l');
        str.add('l');
        str.add('o');

        reverseString(str);
        System.out.println(str);
    }
}
