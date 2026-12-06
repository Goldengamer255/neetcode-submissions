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

        int leftDepth = 1 + maxDepth(root.left);

        int rightDepth = 1 + maxDepth(root.right);

        int depth = Math.max(leftDepth, rightDepth);

        return depth;
    }
}


// Final Thoughts: 
// Time complexity is O(n) as visiting each node is O(1) across a size of O(n)
// We can implement a dfs and store the max depth per side for dfs which is the number of recursions
// take the max from both sides then return that as the output
// if root is null then we return 0