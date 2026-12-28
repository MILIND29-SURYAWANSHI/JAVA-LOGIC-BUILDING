// LeetCode 42 - Trapping Rain Water
// Brute Force Approach
// Time Complexity: O(n^2)
// Space Complexity: O(1)

class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int totalwater = 0;

        for (int i = 0; i < n; i++) {
            int leftmax = 0;
            int rightmax = 0;

            // Find maximum height on the left side
            for (int j = 0; j <= i; j++) {
                leftmax = Math.max(leftmax, height[j]);
            }

            // Find maximum height on the right side
            for (int j = i; j < n; j++) {
                rightmax = Math.max(rightmax, height[j]);
            }

            // Calculate water stored at this position
            totalwater += Math.min(leftmax, rightmax) - height[i];
        }

        return totalwater;
    }
}
