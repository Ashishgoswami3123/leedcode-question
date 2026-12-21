class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        fint(root,targetSum,new ArrayList<>());
        return ans;
    }
    void fint(TreeNode root,int sum,List<Integer> list){
        if(root==null) return;
        list.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==root.val){
                ans.add(new ArrayList<>(list));
            }
          
        }
        else{
            fint(root.left,sum-root.val,list);
            fint(root.right,sum-root.val,list);
        }
        list.remove(list.size()-1);
    }
}