/**
 * Add Two Numbers
 *
 * Each linked list stores a number in reverse order.
 * Add the two numbers and return the sum as a linked list.
 *
 * Example:
 * l1 = 2 -> 4 -> 3 (represents 342)
 * l2 = 5 -> 6 -> 4 (represents 465)
 * Result = 7 -> 0 -> 8 (represents 807)
 *
 * Time Complexity: O(max(m, n))
 * Space Complexity: O(max(m, n)) for the result list
 */
public class AddTwoNumbers {

    // Definition of a singly linked-list node.
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        // Continue while either list has nodes or a carry remains.
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;

            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return dummy.next;
    }

    // Helper method to print a linked list.
    private static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(" -> ");
            }
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // 2 -> 4 -> 3 represents 342.
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // 5 -> 6 -> 4 represents 465.
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        ListNode result = addTwoNumbers(l1, l2);

        System.out.print("Sum: ");
        printList(result); // Output: 7 -> 0 -> 8
    }
}
