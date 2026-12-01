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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode leftPrev = dummy;

        for (int i = 1; i < left; i++) {
            leftPrev = leftPrev.next;
        }

        ListNode leftNode = leftPrev.next;
        ListNode rightNode = leftNode;

        for (int i = left; i < right; i++) {
            rightNode = rightNode.next;
        }

        ListNode afterRight = rightNode.next;
        ListNode prev = afterRight;
        ListNode curr = leftNode;

        while (curr != afterRight) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        leftPrev.next = rightNode;
        return dummy.next;
    }
}