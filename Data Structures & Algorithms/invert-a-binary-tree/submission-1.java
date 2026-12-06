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

// Final Thoughts:
// I check if the node is null first, because that's the end of a branch and there's nothing to swap, so I return null.
// Then I swap the left and right children of the current node, using a temp variable so I don't lose the old left child.
// I call invertTree on root.left and then on root.right, which does the same swap for every node in each subtree.
// Each call only handles its own node and resumes where it paused once its children finish, so no node is ever swapped twice.
// When both subtrees are finished I return root.
// Time complexity is O(n) since each node is visited once.
// Space complexity is O(h) for the recursion call stack, which is O(log n) for a balanced tree and O(n) in the worst case where the tree is a single chain.