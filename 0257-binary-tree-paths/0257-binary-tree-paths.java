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
    public void helper(TreeNode root, ArrayList<String> list ,String s){
        if(root ==null  ) { 
            return ;
        }
        if(root.left==null && root.right==null){////path dundh liya hai sahi jagaj p
            s+=root.val;  // last val in ex 1 ut s 5
            list.add(s);
            return ;
        }

       
       // If the current node is not a leaf:
       //Add its value to the path
       //Add "->"
       //Recur explore the left and right children.
        helper(root.left,list,s+root.val+"->");
        helper(root.right,list,s+root.val+"->");

    }
    public List<String> binaryTreePaths(TreeNode root) {
        ArrayList<String> list = new ArrayList<>();
        
        helper(root,list,"");
        return list;
        
    }
}