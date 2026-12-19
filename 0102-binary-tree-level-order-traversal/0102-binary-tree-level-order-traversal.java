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
        int left = height(root.left);
        int right = height(root.right);

        return 1 + Math.max(left, right);
    }

    public void print(TreeNode root, int n, ArrayList<Integer> arr) {

        if (root == null) {
            return;
        }
        if (n == 1) {
            arr.add(root.val);
            return;
        }
        print(root.left, n - 1, arr);
        print(root.right, n - 1, arr);
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int level = height(root);
        for (int i = 1; i <= level; i++) {
            ArrayList<Integer> arr = new ArrayList<>();
            //ans.add(print(root, i, arr)); syntax is wrong
            print(root,i,arr);
            ans.add(arr);
        }

        return ans;

    }
}