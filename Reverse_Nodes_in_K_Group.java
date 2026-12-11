/**
 * LeetCode - Reverse Nodes in K-Group
 * Time: O(n), Auxiliary Space: O(n / k) due to recursion.
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode current = head;
        int count = 0;

        // Check whether k nodes are available.
        while (current != null && count < k) {
            current = current.next;
            count++;
        }

        // Reverse only when a complete group of k nodes exists.
        if (count == k) {
            current = reverseKGroup(current, k);

            while (count > 0) {
                ListNode temp = head.next;
                head.next = current;
                current = head;
                head = temp;
                count--;
            }

            head = current;
        }

        return head;
    }
}
