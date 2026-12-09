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
    boolean visit = false;
     void solve(TreeNode root , int val){
        if(root == null) return;
        if(visit) return;

        if(val < root.val){
            if(root.left != null){
                solve(root.left , val);
            }else{
                root.left = new TreeNode(val);
                visit = true;
            }
        }else if(val > root.val){
            if(root.right != null){
                solve(root.right , val);
            }else{
                root.right = new TreeNode(val);
                visit = true;
            }
        }
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);
        solve(root, val);
        return root;
    }
}