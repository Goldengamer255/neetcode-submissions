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

// Final Thoughts:
// I go through the list one node at a time, using a HashSet of nodes (not values) to remember which ones I've already visited.
// If the next node is one I've already seen, the list loops back on itself, so I return true.
// If I get to a node whose next is null, I've reached the end of the list without looping, so I return false.
// I only go through the list once and each HashSet lookup is O(1), so the time complexity is O(n).
// The HashSet can end up holding every node, so the space complexity is O(n).