class Solution {
    //Approach : DFS (I easily crack DFS logic after Island )
    // Time :  O(M*N) 
    // Space : O(M*N)

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int target = image[sr][sc];
        if (target == color) {
          return image;
          }
     
        dfs(image,sr,sc,color,target);
        // image[sr][sc] = color

        return image;
    }

    //DFS logic
    private void dfs(int[][] image , int r,int c,int color,int target)
    {
         if( r<0 || c<0 || r>=image.length || c>=image[0].length || image[r][c] != target )
            return;

         image[r][c] = color;

         //explore all four directions
         dfs(image,r+1,c,color,target); // up
         dfs(image,r-1,c,color,target); //down  
         dfs(image,r,c+1,color,target); //right  
         dfs(image,r,c-1,color,target); //left     
    }
}