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
    public int Left(TreeNode root){
        if(root == null) return 0;

        int left = 1 + Left(root.left);
        return left;
    }
     public int Right(TreeNode root){
        if(root == null) return 0;

        int right = 1 + Right(root.right);
        return right;
    }

   public int solve(TreeNode root){
    if(root == null) return 0;

    int left = Left(root);
    int right = Right(root);

    if(left == right){
        return (1 << left) - 1;
    }

    return 1 + solve(root.left) + solve(root.right);
}
    public int countNodes(TreeNode root) {
        return solve(root);
    }
}