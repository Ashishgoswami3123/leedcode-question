
class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
            int n = postorder.length;
               return build(0,n-1,0,n-1, inorder,postorder);
        
    }
    public  TreeNode build(int poslo,int poshi, int inlo, int inhi,int[] inorder ,int[]postorder ){
        
         if(poslo>poshi) return null;
        // int val = postorder[poshi];
        TreeNode root = new TreeNode( postorder[poshi]);
        int r = -1;
        for(int i = inlo ;i<=inhi;i++){
            if(inorder[i]== postorder[poshi]){
                r = i;
                break;
            }
        }
    
        root.left = build(poslo,poslo+(r-inlo)-1,inlo,r-1,inorder ,postorder);
        root.right = build(poslo+(r-inlo),poshi-1,r+1,inhi,inorder ,postorder);
      
        return root;
    
    }
}