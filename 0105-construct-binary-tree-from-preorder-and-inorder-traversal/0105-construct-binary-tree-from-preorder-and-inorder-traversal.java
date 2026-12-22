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
    public TreeNode helper(int[] preorder, int prelow, int prehigh, int[] inorder, int inlow, int inhigh) {
        if (prelow > prehigh)
            return null;

        TreeNode root = new TreeNode(preorder[prelow]);

        int index = inlow;
        while (inorder[index] != preorder[prelow]) {
            index++;
        }

        int leftsize = index - inlow;


        root.left = helper(preorder, prelow + 1, prelow + leftsize, inorder, inlow, index - 1);
        root.right = helper(preorder, prelow + leftsize + 1, prehigh, inorder, index + 1, inhigh);
        //copy for undernstanigng these 

        return root;

    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        return helper(preorder, 0, n - 1, inorder, 0, n - 1);

    }
}