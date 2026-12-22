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

    public void helper(List<List<Integer>> ans, List<Integer> arr, TreeNode root, int targetSum) {
        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            arr.add(root.val);
            if (targetSum == root.val) {
                List<Integer> copy = new ArrayList<>();
                for (int i = 0; i < arr.size(); i++) {
                    copy.add(arr.get(i));
                }
                ans.add(copy);
            }
            //bscktrsck
            arr.remove(arr.size() - 1);
            return;// thi return is of helper fxn (a) not whole helper fxn
        }

        arr.add(root.val);
        int remain = targetSum - root.val;
        helper(ans, arr, root.left, remain);
        helper(ans, arr, root.right, remain);
        arr.remove(arr.size() - 1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        helper(ans, arr, root, targetSum);
        return ans;
    }


}


    