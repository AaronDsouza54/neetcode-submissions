/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isSubtree(root: TreeNode?, subRoot: TreeNode?): Boolean {
        if (root == null) {
            return false
        }

        if (root?.`val` == subRoot?.`val`) {
            return isSameTree(root, subRoot) || isSubtree(root?.left, subRoot) || isSubtree(root?.right, subRoot)
        }

        return isSubtree(root?.left, subRoot) || isSubtree(root?.right, subRoot)
    }

    fun isSameTree(tree1: TreeNode?, tree2: TreeNode?): Boolean {
        if ((tree1 == null && tree2 != null) || (tree1 != null && tree2 == null)) {
            return false
        }
        if (tree1 == null && tree2 == null) {
            return true
        }

        return tree1?.`val` == tree2?.`val` && isSameTree(tree1?.left, tree2?.left) && 
                isSameTree(tree1?.right, tree2?.right)
    }
}
