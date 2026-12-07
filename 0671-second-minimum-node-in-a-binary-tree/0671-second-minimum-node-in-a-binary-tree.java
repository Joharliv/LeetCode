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
    public int findSecondMinimumValue(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        long min = root.val;
        long second = Long.MAX_VALUE;

        q.add(root);
        while(!q.isEmpty()){
            int level = q.size();
            for(int i =0;i<level;i++){
                TreeNode curr = q.poll();
                if(curr.val > min && curr.val < second){
                    second = curr.val;
                }

                if(curr.left != null){
                    q.add(curr.left);
                }
                if(curr.right != null){
                    q.add(curr.right);
                }
            }
        }

        return second == Long.MAX_VALUE ? -1 : (int)second;
    }
}