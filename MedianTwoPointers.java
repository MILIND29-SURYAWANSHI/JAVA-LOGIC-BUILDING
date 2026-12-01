// LeetCode 4: Median of Two Sorted Arrays
// Approach: Two Pointers (merge without creating another array)
// Time: O(m + n) | Space: O(1)

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int total = m + n;
        int i = 0, j = 0;
        int prev = 0, curr = 0;

        for (int count = 0; count <= total / 2; count++) {
            prev = curr;

            if (i < m && j < n) {
                if (nums1[i] <= nums2[j]) {
                    curr = nums1[i++];
                } else {
                    curr = nums2[j++];
                }
            } else if (i < m) {
                curr = nums1[i++];
            } else {
                curr = nums2[j++];
            }
        }

        if (total % 2 == 1) {
            return curr;
        }
        return ((double) prev + curr) / 2.0;
    }
}
