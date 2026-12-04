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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                // attach list1's node to tail, then move list1 forward
                tail.next = list1; // attaches the head node of list1 to the end of the output list
                list1 = list1.next; // list1 now points at its next unused node
            } else {
                // attach list2's node to tail, then move list2 forward
                tail.next = list2;
                list2 = list2.next;
            }
            // move tail onto the node we just attached
            tail = tail.next;
        }

        // the loop only stops when one list is null, so the other holds a sorted remainder
        // attach it in one step, no loop needed
        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }

        // dummy is a placeholder 0 so the first node needs no special case
        // the real head is dummy.next
        return dummy.next;
    }
}

// Initial/Final Thoughts:
// Each list is sorted, so I compare the two heads and attach the node with the smaller value to the result.
// I repeat that, moving the pointer of whichever list I took from.
// When one list runs out, I attach the rest of the other list, since it's already sorted.
// I'm splicing the existing nodes together, not creating new ones. The only new node is the dummy.
// Time complexity is O(n + m) since each node is used once.
// Space complexity is O(1) since I only create the dummy node and rewire the existing ones.