/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        if (head.next == null || head.next.next == null) {
            return;
        }

        ListNode middleNode = findMiddleNode(head);
        ListNode temp = head;
        ListNode head2 = reverseList(middleNode);
        ListNode head3 = temp.next;
        int counter = 0;
        ListNode t = head;

        while (head2 != null && head3 != null) {
            if (isEven(counter++)) {
                temp.next = head2;
                head2 = head2.next;
            } else {
                temp.next = head3;
                head3 = head3.next;
            }
            temp = temp.next;
        }

        while(head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        while(head3 != null) {
            temp.next = head3;
            head3 = head3.next;
            temp = temp.next;
        }
    }

    // 0 1 2       6 5 4 3
    // 0 6 1 5 2 4 3

    private boolean isEven(int number) {
        return number % 2 == 0;
    }

    private ListNode findMiddleNode(ListNode head) {
        ListNode slow = head, fast = head, prev = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            prev = slow;
            slow = slow.next;
        }

        if(fast == null) {
            prev.next = null;
            return slow;
        } else {
            prev = slow.next;
            slow.next = null;
            return prev;
        }
    }

    private ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = reverseList(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
}
