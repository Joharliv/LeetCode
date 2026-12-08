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
    public int[] findMode(TreeNode root) {
        HashMap<Integer , Integer> map = new HashMap<>();

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int level = q.size();
            for(int i =0;i<level;i++){
                TreeNode curr = q.poll();
                map.put(curr.val , map.getOrDefault(curr.val , 0)+1);

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }
        }
        
        int max = -1;
        int count = 0;
        for(int key : map.keySet()){
            max = Math.max(max , map.get(key));
        }

        for(int val : map.values()){
            if(val == max)count++;
        }

        int[] res = new int[count];
        int idx = 0;
        for(int key : map.keySet()){
            if(map.get(key) == max){
                res[idx] = key;
                idx++;
            }
        }

        return res;
    }
}