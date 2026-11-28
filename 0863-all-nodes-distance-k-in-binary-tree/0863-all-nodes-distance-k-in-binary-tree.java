/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    
    void findParent(TreeNode root, HashMap<TreeNode,TreeNode> map){
        if(root == null) return;

        if(root.left != null){
            map.put(root.left , root);
            findParent(root.left , map);
        }
        if(root.right != null){
            map.put(root.right , root);
            findParent(root.right, map);
        }
    }
    
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
       HashMap<TreeNode,TreeNode> map = new HashMap<>();
       findParent(root,map);
       Queue<TreeNode> q = new LinkedList<>();
       HashMap<Integer,Boolean> vis = new HashMap<>();

       q.add(target);
       vis.put(target.val,true);
       int len = 0;
       while(!q.isEmpty()){
        int n = q.size();
        if(len++ == k) break;
            while(n-- > 0){
                TreeNode node = q.poll();

                if(node.left != null && !(vis.containsKey(node.left.val))){
                    vis.put(node.left.val,true);
                    q.add(node.left);
                }
                 if(node.right != null && !(vis.containsKey(node.right.val))){
                    vis.put(node.right.val,true);
                    q.add(node.right);
                }

                if(map.containsKey(node) && !(vis.containsKey(map.get(node).val))){
                    vis.put(map.get(node).val,true);
                    q.add(map.get(node));
                }
            }
       }
    List<Integer>  list = new ArrayList<>();
       while(!q.isEmpty()){
        list.add(q.poll().val);
       }
        return list;
    }
}

      