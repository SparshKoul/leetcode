class Solution {

    public TreeNode helper(int[] postorder, int postlow, int posthigh,int[] inorder, int inlow, int inhigh) {

        if (postlow > posthigh)
            return null;

        TreeNode root = new TreeNode(postorder[posthigh]);

        int index = inlow;

        while (inorder[index] != postorder[posthigh]) {
            index++;
        }

        int leftsize = index - inlow;

        root.left = helper(postorder, postlow, postlow + leftsize - 1, inorder, inlow, index - 1);

        root.right = helper(postorder, postlow + leftsize, posthigh - 1, inorder, index + 1, inhigh);

        return root;
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = postorder.length;

        return helper(postorder, 0, n - 1, inorder, 0, n - 1);
    }
}