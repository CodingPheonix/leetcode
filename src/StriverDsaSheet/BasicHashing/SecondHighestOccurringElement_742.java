package StriverDsaSheet.BasicHashing;

import java.util.HashMap;
import java.util.Objects;

public class SecondHighestOccurringElement_742 {
    public static int secondMostFrequentElement(int[] nums) {
        if (nums.length <= 1) return -1;
        if (nums.length == 2) return Math.min(nums[0], nums[1]);

        HashMap<Integer, Integer> map = new HashMap<>(nums[0], 1);
        int[] max = new int[]{-1, -1};

        for (int num : nums) {
            if (map.containsKey(num)) {
                map.replace(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }

            if (max[0] == -1 || map.get(num) > map.get(max[0])) {
                max[1] = max[0];
                max[0] = num;
            } else if (map.get(num).equals(map.get(max[0]))) {
                if (num < max[0]) {
                    max[1] = max[0];
                    max[0] = num;
                }
            } else if (max[1] == -1 ||
                    map.get(num) > map.get(max[1]) ||
                    (map.get(num).equals(map.get(max[1])) && num < max[1])) {
                max[1] = num;
            }
        }

        return max[1];
    }

    static void main() {
        System.out.println(secondMostFrequentElement(new int[]{100,200,200,300,300}));
    }
}
