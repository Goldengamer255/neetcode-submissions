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
    int best = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        depth(root);
        return best;
    }

    private int depth(TreeNode node) {
        if (node == null) return 0;

        int left = depth(node.left);
        int right = depth(node.right);

        best = Math.max(best, left + right);   // longest path bending at this node

        return 1 + Math.max(left, right);      // depth, handed up to the parent
    }
}


// Intial/Final Thoughts:
// The diameter is the longest path between any two nodes, and every path has one turning point, which is the highest node on it.
// At each node, the longest path turning there is the left depth plus the right depth, so I check that against a best value.
// If the node is null I return 0, since it adds no depth.
// I get the depth of the left and right sides by recursing, update best with left + right, then return 1 + the larger of left and right so the parent gets this node's depth.
// best is a field outside the method so every call shares one value, because a local variable would give each call its own copy.
// There are two functions: the helper does the recursion and returns the depth, and the outer method starts it and returns best.
// Time complexity is O(n) since each node is visited once.
// Space complexity is O(h) for the recursion call stack, which is O(log n) for a balanced tree and O(n) for a chain.
