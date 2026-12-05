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
 class Solution{
    
    public List<Integer> preorderTraversal(TreeNode root) {
       TreeNode curr = root;
       ArrayList<Integer> list = new ArrayList<>();
       while(curr != null){
       
        if(curr.left != null){
            TreeNode prev = curr.left;
            while(prev.right != null && prev.right != curr){
                prev = prev.right;
            }
            if(prev.right == null){
                 list.add(curr.val);
                prev.right = curr;
                curr = curr.left;
            }else if(prev.right == curr){
                prev.right = null;
                curr = curr.right;
            }
        }else{
             list.add(curr.val);
            curr = curr.right;
        }
       }
       return list;
    }
}
