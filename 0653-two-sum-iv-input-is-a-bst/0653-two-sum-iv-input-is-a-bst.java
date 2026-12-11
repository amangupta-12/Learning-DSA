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
    HashMap<Integer,Integer> map = new HashMap<>();

    boolean solve(TreeNode root, int k){
        if(root == null) return false;

        if(map.containsKey(k-root.val)){
            return true;
        }else{
            map.put(root.val,root.val);
        }

        boolean left =  solve(root.left,k);
        boolean right = solve(root.right,k);

        return left || right;
    }
    public boolean findTarget(TreeNode root, int k) {
        return solve(root,k);
    }
}