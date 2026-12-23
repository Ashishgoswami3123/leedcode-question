
class Solution {
    public TreeNode bstFromPreorder(int[] pre) {
       int n = pre.length;
        int [] in = Arrays.copyOf(pre,n);
        Arrays.sort(in);
        
         return build(0,n-1,0,n-1, in,pre);
             }


             public static TreeNode build(int prelo,int prehi, int inlo, int inhi,int[] inorder ,int[]preorder ) {
                 if(prelo>prehi) return null;
                 int val = preorder[prelo];
                TreeNode root = new TreeNode(val);
                 int r = -1;
                 for(int i = inlo;i<=inhi;i++){
                     if(inorder[i]==val){
                         r = i;
                         break;
                     }
                 }
                 int count = r-inlo;
                 root.left = build(prelo+1,prelo+count,inlo,r-1,inorder ,preorder);
                 root.right = build(prelo+1+count,prehi,r+1,inhi,inorder ,preorder);
                  return root; 
    }
}