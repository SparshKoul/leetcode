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
        if (root == null)
            return null;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);

        return root;

    }

    public boolean isSymmetric(TreeNode root) {

        TreeNode l = root.left;
        TreeNode r = root.right;

        TreeNode x = invertTree(root.right);

        //now check if these two trees are smae 

        return isSameTree(l,x);


    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) {
            return true;
        }
         if(p==null || q==null) {
            return false;
        }

        if(q.val !=p.val)return false;

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);

        
    }
}