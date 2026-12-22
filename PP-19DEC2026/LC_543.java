  // post Order becuase we need to find the height of the left and    right sub tree , based on that we calc the diameter sub-tree

  /* 
  Time : O(n)
  Space : O(n)
  */
class Solution {

    int maxDiameter =  0;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);

        return maxDiameter;
    }

    private int height(TreeNode root)
    {
         if(root == null)
           return 0;

         int left =  height(root.left);
         int right = height(root.right);

         maxDiameter = Math.max(maxDiameter,left+right);

         return 1 + Math.max(left,right); 
    }
}