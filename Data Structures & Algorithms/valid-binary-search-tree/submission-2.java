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
    public boolean isValidBST(TreeNode root) {
        return validate(root, -1000000000, 1000000000);
    }

    public boolean validate(TreeNode root, int low, int high) {
        if (root == null) return true;

        if (root.val <= low || high <= root.val) {
            return false;
        }

        return validate(root.left, low, root.val) && validate(root.right, root.val, high);
    }
}
