// LeetCode 4: Median of Two Sorted Arrays
// Approach: Binary Search on Partition
// Time: O(log(min(m, n))) | Space: O(1)

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Binary-search the smaller array.
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length, n = nums2.length;
        int low = 0, high = m;

        while (low <= high) {
            int partitionX = low + (high - low) / 2;
            int partitionY = (m + n + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0)
                    ? Integer.MIN_VALUE : nums1[partitionX - 1];
            int minRightX = (partitionX == m)
                    ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0)
                    ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minRightY = (partitionY == n)
                    ? Integer.MAX_VALUE : nums2[partitionY];

            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
                if ((m + n) % 2 == 0) {
                    int leftMax = Math.max(maxLeftX, maxLeftY);
                    int rightMin = Math.min(minRightX, minRightY);
                    return ((double) leftMax + rightMin) / 2.0;
                }
                return Math.max(maxLeftX, maxLeftY);
            }

            if (maxLeftX > minRightY) {
                high = partitionX - 1;
            } else {
                low = partitionX + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays must be sorted.");
    }
}
