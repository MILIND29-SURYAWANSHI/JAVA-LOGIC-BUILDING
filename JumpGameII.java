/**
 * LeetCode 45 - Jump Game II
 * Approach: Greedy
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class JumpGameII {

    public int jump(int[] nums) {
        int jumps = 0;
        int farthest = 0;
        int currentEnd = 0;

        // We do not need to jump from the last index.
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            // Reached the end of the current jump range.
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        JumpGameII solution = new JumpGameII();

        int[] nums1 = {2, 3, 1, 1, 4};
        int[] nums2 = {2, 3, 0, 1, 4};

        System.out.println(solution.jump(nums1)); // Output: 2
        System.out.println(solution.jump(nums2)); // Output: 2
    }
}
