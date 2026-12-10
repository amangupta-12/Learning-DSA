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
    TreeNode solve(int[] pre , int st , int end){
        if(st > end) return null;
        TreeNode root = new TreeNode(pre[st]);
        int idx = end + 1;
        for(int i = st+1;i<=end;i++){
            if(pre[st] < pre[i]){
                idx = i;
                break;
            }
        }
        root.left = solve(pre,st+1 ,idx-1);
        root.right = solve(pre,idx,end);

        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        return solve(preorder , 0 , preorder.length-1);
    }
}