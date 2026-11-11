package TopicWiseQuestions.Array;

import java.util.Arrays;

public class Find_first_and_last_position_element_in_sorted_array_34 {
    public static int[] searchRange(int[] nums, int target) {
        int first = findBoundary(nums, target, true);
        int last = findBoundary(nums, target, false);

        return new int[]{first, last};
    }

    private static int findBoundary(int[] nums, int target, boolean findFirst) {
        int start = 0;
        int end = nums.length - 1;
        int result = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                result = mid;

                if (findFirst) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            else if (nums[mid] < target) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        return result;
    }

    static void main() {
        int[] nums = new int[]{5,7,7,8,8,8,9,9,10};
        int target = 9;
        System.out.println(Arrays.toString(searchRange(nums, target)));
    }
}
