/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public int maxDepth(Node root) {
        if(root == null) return 0;

        int depth = 0;
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int level = q.size();

            for(int i=0;i<level;i++){
                Node curr = q.poll();

                for(Node child : curr.children) q.add(child);
                            
            }
            depth++;
        }

        return depth;
    }
}