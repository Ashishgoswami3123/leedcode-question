
class Solution {
     public static boolean exit(TreeNode root,int val){
        if(root==null) return false;
        if(root.val==val) return true;
        return exit(root.left,val) || exit(root.right,val);
    
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
      int m =p.val;
            int n = q.val;
        if(root.val==m || root.val==n) return root;
        boolean pintleft = exit(root.left,m);
        boolean qintleft = exit(root.left,n);
        if(pintleft && qintleft ) return lowestCommonAncestor(root.left, p, q);
        else if(!pintleft && !qintleft ) return lowestCommonAncestor(root.right, p, q);
        else return root;
    }
   
}