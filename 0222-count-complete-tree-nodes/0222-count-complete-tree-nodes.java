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

    int lenLeft(TreeNode root){
        if(root == null) return 0;
       int h = 0;
       while(root != null){
        h++;
        root = root.left;
       }
        return  h;
    }
    
    int lenRight(TreeNode root){
        if(root == null) return 0;
       int h = 0;
       while(root != null){
        h++;
        root = root.right;
       }
        return  h;
    }
    int solve(TreeNode root) {
    if(root == null) return 0;

    int left = lenLeft(root.left);
    int right = lenRight(root.right);

    if(left == right) {
        return (int)Math.pow(2, left + 1) - 1;
    }

    return 1 + solve(root.left) + solve(root.right);
}
    public int countNodes(TreeNode root) {
        return solve(root);
    }
}