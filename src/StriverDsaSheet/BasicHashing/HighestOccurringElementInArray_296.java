package StriverDsaSheet.BasicHashing;

import java.util.HashMap;
import java.util.Objects;

public class HighestOccurringElementInArray_296 {
    public static int mostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>(nums[0], 1);
        int max = nums[0];

        for (int i = 0; i < nums.length; i++){
            if (map.containsKey(nums[i])){
                map.replace(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }

            if (Objects.equals(map.get(nums[i]), map.get(max))) {
                max = Math.min(nums[i], max);
                continue;
            }

            max = (map.get(nums[i]) > map.get(max)) ? nums[i] : max;
        }

        return max;
    }

    static void main() {
        System.out.println(mostFrequentElement(new int[]{10000,10000,9999,9999}));
    }
}
