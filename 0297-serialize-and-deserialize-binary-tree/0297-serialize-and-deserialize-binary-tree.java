/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> q = new LinkedList<>();

        if (root == null) {
            sb.append("N,");
        } else {
            q.add(root);
            sb.append(root.val).append(',');

            while (!q.isEmpty()) {
                int n = q.size();

                while (n-- > 0) {
                    TreeNode node = q.poll();

                    if (node == null) {
                        sb.append("N,");
                    } else {
                        if (node.left != null) {
                            sb.append(node.left.val);
                            sb.append(',');
                            q.add(node.left);
                        } else {
                            sb.append("N,");
                        }

                        if (node.right != null) {
                            sb.append(node.right.val);
                            sb.append(',');
                            q.add(node.right);
                        } else {
                            sb.append("N,");
                        }
                    }

                }
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.

    public TreeNode deserialize(String data) {
        Queue<TreeNode> q = new LinkedList<>();
        String[] arr = data.split(",");

        if (data.equals("N,") || data.equals("N"))
            return null;

        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));

        q.add(root);
        int i = 1;
        while (!q.isEmpty()) {

            TreeNode node = q.poll();

            if (i < arr.length && !arr[i].equals("N")) {
                node.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(node.left);
            }

            i++;
            if (i < arr.length && !arr[i].equals("N")) {
                node.right = new TreeNode(Integer.parseInt(arr[i]));
                q.add(node.right);
            }
            i++;
        }

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));