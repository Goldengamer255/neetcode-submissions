/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = maxDepth(root.left);

        int rightDepth = maxDepth(root.right);

        int depth = 1 + Math.max(leftDepth, rightDepth);

        return depth;
    }
}


// Final Thoughts:
// If the node is null, there's nothing there, so the depth is 0 and I return 0.
// Otherwise I recurse into root.left and root.right, and each call returns the depth of its own subtree.
// The adding happens on the way back up. Each node adds 1 for the step down to its child, then I take the larger side with Math.max.
// I only keep the deeper side, so the shorter side's number is thrown away.
// I don't use a depth variable, because each call has its own copy and they don't share it. The return values carry the depth instead.
// Time complexity is O(n) since each node is visited once.
// Space complexity is O(h) for the recursion call stack, which is O(log n) for a balanced tree and O(n) if the tree is a single chain.