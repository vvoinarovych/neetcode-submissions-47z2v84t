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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        doSerialize(root, sb);
        return sb.toString();
    }

    private void doSerialize(TreeNode node, StringBuilder sb){
        if(node == null){
            sb.append("#").append(",");
            return;
        }
        sb.append(node.val).append(",");
        doSerialize(node.left, sb);
        doSerialize(node.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Deque<String> q = new ArrayDeque<>(Arrays.asList(data.split(",")));
        return des(q);
    }

    private TreeNode des(Deque<String> q){
        String node = q.poll();
        if(node.equals("#")){
            return null;
        }
        TreeNode result = new TreeNode(Integer.parseInt(node));
        result.left = des(q);
        result.right = des(q);
        return result;
    }
}
