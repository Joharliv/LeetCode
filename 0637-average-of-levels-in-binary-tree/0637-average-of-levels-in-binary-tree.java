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
    public List<Double> averageOfLevels(TreeNode root) {

        List<Double> list = new LinkedList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int level = q.size();
            long sum = 0;
            int count = 0;
            for(int i =0;i<level;i++){
               TreeNode curr = q.poll();
               sum += curr.val;
               count++;

               if(curr.left != null){
                  q.add(curr.left);
               }
               if(curr.right != null){
                  q.add(curr.right);
               }
            }

            double avg = (double)sum/count;
            list.add(avg);
        }
       return list;
    }
}