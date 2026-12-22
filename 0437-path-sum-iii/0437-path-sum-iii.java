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
    public int countpath(TreeNode node, long targetSum) {
        if (node == null)
            return 0;

        int count = 0;
        if (node.val == targetSum)
            count++;

        count += countpath(node.left, targetSum - node.val);
        count += countpath(node.right, targetSum - node.val);

        return count;
    }

    public int pathSum(TreeNode root, int targetSum) {

        if (root == null)
            return 0;

        int count = countpath(root, targetSum);

        return  count+ pathSum(root.left, targetSum) + pathSum(root.right, targetSum);

    }
}