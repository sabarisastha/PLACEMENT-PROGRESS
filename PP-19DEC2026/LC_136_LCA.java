    // PostOrder (DFS) -  because we need to check left/ right has  target node after that we will decide to return left , right or their root node 
     //Time complexity : O(n) , n->no_of_nodes
    // Space Complexity : O(log n)
    
class Solution {
 
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        if(root == null || root == q || root == p)
          return root;

          TreeNode left =  lowestCommonAncestor(root.left,p,q);
          TreeNode right = lowestCommonAncestor(root.right,p,q);

          if(left == null)
             return right;
          else if(right == null)
             return left;
          else
            return root;      
    }
}