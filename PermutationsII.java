import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 47 - Permutations II
 * Approach: Backtracking + Sorting
 * Time Complexity: O(n * n!)
 * Auxiliary Space Complexity: O(n), excluding the result.
 */
public class PermutationsII {

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);
        boolean[] used = new boolean[nums.length];

        backtrack(nums, used, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(int[] nums, boolean[] used,
                           List<Integer> current,
                           List<List<Integer>> result) {

        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Skip an equal value if its previous copy has not
            // been used in the current permutation path.
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            used[i] = true;
            current.add(nums[i]);

            backtrack(nums, used, current, result);

            // Undo the choice before trying another element.
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        PermutationsII solution = new PermutationsII();

        int[] nums1 = {1, 1, 2};
        int[] nums2 = {1, 2, 3};

        System.out.println(solution.permuteUnique(nums1));
        System.out.println(solution.permuteUnique(nums2));
    }
}
