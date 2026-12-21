package StriverDsaSheet.BasicHashing;

import java.util.HashMap;

public class SumOfHeighestNDLowestFrequency_749 {
    public static int sumHighestAndLowestFrequency(int[] nums) {
        if (nums.length <= 1) return -1;
        if (nums.length == 2) return Math.min(nums[0], nums[1]);

        HashMap<Integer, Integer> map = new HashMap<>(nums[0], 1);

        int heighest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;

        for (int num: nums){
            if (map.containsKey(num)) {
                map.replace(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }

            heighest = map.get(num) > heighest ? map.get(num) : heighest;
            lowest = map.get(num) < lowest ? map.get(num) : lowest;
        }

        return heighest + lowest;
    }

    static void main() {
        System.out.println(sumHighestAndLowestFrequency(new int[]{1, 2, 2, 3, 3, 3}));
    }
}
