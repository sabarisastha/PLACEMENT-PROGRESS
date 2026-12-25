/*
   
  Initially I struggle to understand cycle detection using two visited arrays , after too long I got clear picture about how actually that current path visited and node (global) visited .
  Now I figured out when curr path visited (dfsVis) and global visited is true that time we conclude here is a cycle 
  
  Time : O(V+E)
  Space :O(V+E)

*/

// LC 207 - Course Schedule I
class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build directed graph: prereq -> course
        for (int[] p : prerequisites) {
            int course = p[0];
            int prereq = p[1];
            adj.get(prereq).add(course);
        }

        int[] vis = new int[n];
        int[] dfsVis = new int[n];

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                if (dfs(i, adj, vis, dfsVis)) {
                    return false; // cycle found -> cannot finish all courses
                }
            }
        }
        return true; // no cycle found -> can finish
    }

    // Returns true if a cycle is detected, false otherwise
    private boolean dfs(int curr, ArrayList<ArrayList<Integer>> adj, int[] vis, int[] dfsVis) {
        vis[curr] = 1;
        dfsVis[curr] = 1;

        for (int node : adj.get(curr)) {
            if (vis[node] == 0) {
                if (dfs(node, adj, vis, dfsVis)) {
                    return true; // cycle found deeper
                }
            } else if (dfsVis[node] == 1) {
                return true; // back edge to active path -> cycle found!
            }
        }

        dfsVis[curr] = 0; // backtrack: remove from active path
        return false;
    }
}