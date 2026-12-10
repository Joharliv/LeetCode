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
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root == null) return false;
        
        int x_depth = 1;
        int y_depth = 1;
        TreeNode x_parent = null;
        TreeNode y_parent = null;
        int tree_depth = 1;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int level = q.size();
            

            for(int i=0;i<level;i++){
                TreeNode curr = q.poll();

                if(curr.val == x)x_depth = tree_depth;
                if(curr.val == y)y_depth = tree_depth;

                if(curr.left != null) {
                    if(curr.left.val == x) x_parent = curr;
                    if(curr.left.val == y) y_parent = curr;
                    q.add(curr.left);
                }
                if(curr.right != null) {
                    if(curr.right.val == x) x_parent = curr;
                    if(curr.right.val == y) y_parent = curr;
                    q.add(curr.right);
                }
            }
            tree_depth++;
        }

        return x_depth == y_depth && x_parent != y_parent;
    }
}