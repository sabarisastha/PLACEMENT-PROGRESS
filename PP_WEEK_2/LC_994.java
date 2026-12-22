// Approach :  BFS 
// Reason   : here we need to spread the rotten orange to the all adj cell so that we use BFS instead of DFS  .
/*  I struggle to understand the bfs logic for this problem ., beacuse i only think about normal bfs logic but here it doesn't work here we need to put the all rotter orange into the queue first */


import java.util.*;

class Solution {

    public int orangesRotting(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();

        int fresh = 0;
        int minutes = 0;

        // Step 1: Find all initially rotten and fresh oranges
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (grid[r][c] == 2) {
                    queue.add(new int[]{r, c});
                }
                else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }

        // Four directions: up, down, left, right
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // Step 2: BFS
        while (!queue.isEmpty() && fresh > 0) {

            int size = queue.size();

            // Process one complete level
            for (int i = 0; i < size; i++) {

                int[] current = queue.poll();

                int row = current[0];
                int col = current[1];

                // Explore four neighbours
                for (int d = 0; d < 4; d++) {

                    int nr = row + dr[d];
                    int nc = col + dc[d];

                    // Check boundaries
                    if (nr >= 0 && nr < rows &&
                        nc >= 0 && nc < cols) {

                        // Check fresh orange
                        if (grid[nr][nc] == 1) {

                            grid[nr][nc] = 2;
                            fresh--;

                            queue.add(new int[]{nr, nc});
                        }
                    }
                }
            }

            minutes++;
        }

        // Step 3: Check remaining fresh oranges
        return fresh == 0 ? minutes : -1;
    }
}
