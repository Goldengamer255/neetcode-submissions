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

// Initial Thoughts:
// What im thinking is that if i just go through the node 1 by 1 
// if the next node is a node less than the current index than thats a loop
// we can just return true at that point
// if we go through the list of nodes and curr reaches 1 without that condition then we can return false
// as we are looping through the node once its O(n)