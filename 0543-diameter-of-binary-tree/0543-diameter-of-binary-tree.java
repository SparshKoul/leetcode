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
    public int height(TreeNode root){ //edges
        if(root==null){
            return 0;
        }
        if(root.left ==null && root.right==null){
            return 0;
        }
        int left = height(root.left);
        int right = height(root.right);

        return 1+ Math.max(left,right);
    }
    public int diameterOfBinaryTree(TreeNode root) {

        if(root==null){
            return 0;
        }

        //diam can be complet at left subtr, right subtr, or pass from curr mode

        int leftd=diameterOfBinaryTree(root.left);
        int rightd=diameterOfBinaryTree(root.right);

        int currd = height(root.left) + height(root.right);

        if(root.left!=null){
            currd+=1;
        }

        if(root.right!=null){
            currd+=1;
        }


        return Math.max(currd,Math.max(leftd,rightd));
        
    }
}