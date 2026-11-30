import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 * Two Sum
 *
 * Given an array of integers and a target, return the indices of two numbers
 * whose sum equals the target.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // Check whether the required number was seen earlier.
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            // Store the current number and its index.
            map.put(nums[i], i);
        }

        return new int[0]; // No valid pair found.
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);
        System.out.println("Indices: " + Arrays.toString(result));
    }
}
