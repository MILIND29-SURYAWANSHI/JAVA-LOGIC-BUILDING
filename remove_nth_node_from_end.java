class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        // Move fast n steps forward.
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Move both pointers until fast reaches the last node.
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // Skip the node that must be removed.
        slow.next = slow.next.next;

        return dummy.next;
    }
}

// LeetCode provides the ListNode class.
