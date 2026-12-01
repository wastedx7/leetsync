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
    public ListNode removeNodes(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode curr = head;

        while(curr != null){
            while(!stack.isEmpty() && stack.peek().val < curr.val){
                stack.pop();
            }
            stack.push(curr);
            curr = curr.next;
        }

        ListNode temp = new ListNode(0);
        ListNode tail = temp;

        Iterator<ListNode> it = stack.descendingIterator();

        while(it.hasNext()){
            tail.next = it.next();
            tail = tail.next;
        }

        return temp.next;
    }
}