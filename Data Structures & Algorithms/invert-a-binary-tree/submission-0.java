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
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }

        // here we switch the left and right
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);

        invertTree(root.right);

        return root;
    }
}

// Initial thoughts:
// sooo we first make an output tree node
// the first number is always the same and im thinking for each level since it doubles 
// looked at the hint we are supposed to use dfs so im guessing we go to the bottom level first and just swap left and right then go up the branch and keep doing the same