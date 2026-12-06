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
    public boolean hasCycle(ListNode head) {
        ListNode curr = head;

        HashSet<ListNode> prev_values = new HashSet<>();
        
        while (curr != null) {
            if (curr.next == null) {
                return false;
            }

            if (prev_values.contains(curr.next)) {
                return true;
            } else {
                prev_values.add(curr);
            }

            curr = curr.next;
        }
        return false;
    }
}

