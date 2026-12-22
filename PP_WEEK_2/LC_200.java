class Solution {
    // Aproach : DFS 
    // Time : O(M*N) -> worst case 
    //Space : O(M*N) -> visited nodes 
    public int numIslands(char[][] grid) {

        int islandCount = 0;


        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                 if(grid[i][j] == '1') // if land found  
                  {
                      islandCount++;
                      dfs(grid,i,j); // then explore until we got water
                  }
            }
        }

        return islandCount;
        
    }

    private void dfs(char[][] grid,int i,int j)
    {
        // edge cases and if it is water then return 
          if(i<0 || j<0 || i >= grid.length || j >= grid[0].length || grid[i][j] == '0')
             return;

             grid[i][j] = '0'; // mark as visited 

             dfs(grid,i-1,j); // up 
             dfs(grid,i+1,j); // down
             dfs(grid,i,j-1); // left
             dfs(grid,i,j+1); // right;


    }
}