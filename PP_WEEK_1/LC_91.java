// Approach : DFS 
   /* 
   -Inially i thougth that this is a new concepts so skiped this after  i solved it look similar to Binary tree
   - here in this  question we maintain the min max range for every pass 
   
    */
class Solution {
    public boolean isValidBST(TreeNode root) {
        
        return isValidBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }

    private boolean isValidBST(TreeNode root,int minn,int maxx)
    {
        if(root == null)
          return true;
        
        //ensure the root is with in  the range btw min and maxx
        if(root.val >= maxx || root.val <= minn)
        {
            return false;
        }  
   
        return isValidBST(root.left,minn,root.val) && isValidBST(root.right,root.val,maxx);
    }
}