/** 
    My Approach : level order Traversal 
    Reason :  The question itself gives level order and also we need level by level nodes .,
    here one small changes I made , I am using **leftToRight** flag value to reverse the list ., if it is false then we reverse , i change the this variable every level 

    Time  : O(n) 
    Space : O(w)


**/
class Solution {
   
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        boolean leftToRight = false;

        while (!q.isEmpty()) {
            int n = q.size();
            leftToRight = !leftToRight;
            List<Integer> currlist = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                TreeNode curr = q.poll();
                currlist.add(curr.val);

                if (curr.left != null) q.offer(curr.left);
                if (curr.right != null) q.offer(curr.right);
            }

            if (!leftToRight) {
                Collections.reverse(currlist);
            }

            res.add(currlist);
        }

        return res;
    }
}