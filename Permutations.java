import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 46 - Permutations
 * Approach: Backtracking
 * Time Complexity: O(n * n!)
 * Space Complexity: O(n) auxiliary space, excluding the result.
 */
public class Permutations {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> current,
                           List<List<Integer>> result) {

        // A complete permutation contains every element.
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }

            // Choose the element.
            used[i] = true;
            current.add(nums[i]);

            // Explore the next position.
            backtrack(nums, used, current, result);

            // Undo the choice (backtrack).
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        Permutations solution = new Permutations();

        int[] nums1 = {1, 2, 3};
        int[] nums2 = {0, 1};
        int[] nums3 = {1};

        System.out.println(solution.permute(nums1));
        System.out.println(solution.permute(nums2));
        System.out.println(solution.permute(nums3));
    }
}
