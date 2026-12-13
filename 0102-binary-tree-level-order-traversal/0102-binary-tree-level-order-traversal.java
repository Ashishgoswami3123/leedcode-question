class pair{
    int level;
    TreeNode node;
    pair(TreeNode node, int level){
        this.node = node;
        this.level = level;
    }
}
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<pair> q = new LinkedList<>();
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l1 = new ArrayList<>();
          if (root == null) return list;
        int currentlevel =0;
        q.add(new pair(root,0));
        while(q.size()>0){
            pair front = q.remove();
            if(front.level!=currentlevel){
                currentlevel++;
                list.add(l1);
               l1 = new ArrayList<>();
            }
           l1.add(front.node.val);
            if(front.node.left!=null) q.add(new pair(front.node.left,front.level+1));
            if(front.node.right!=null) q.add(new pair(front.node.right,front.level+1));
        }
        
    list.add(l1);

        return list;
    }
}