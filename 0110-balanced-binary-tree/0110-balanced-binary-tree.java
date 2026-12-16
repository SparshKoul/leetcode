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
    public int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 0;
        }
        // this fails as root l left "sub tree" k height in example 1  is 1 not 2 so this cond fails in some other test case 
        //how to solve this then 


        int left = height(root.left);
        int right = height(root.right);

        return 1 + Math.max(left, right);
    }

    public boolean isBalanced(TreeNode root) {

        if (root == null) {
            return true;
        }

        int lefth = height(root.left);
        if(root.left!=null) lefth++;

        int righth = height(root.right);
        if(root.right!=null) righth++;

        if(Math.abs(lefth-righth) >1){
            return false;
        }

        return isBalanced( root.left) && isBalanced(root.right);

    }
}