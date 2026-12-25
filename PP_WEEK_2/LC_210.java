/*
    It is same as Course Schedule but additionally we maintain stack to keep the curr path of the dfs ,. if there a cycle then we cannot make the course order then return 0

    Time  : O(V + E)
    Space : O(V + E)
*/
// 210. Course Schedule II
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // prereq -> course
        for (int[] p : prerequisites) {
            int course = p[0];
            int prereq = p[1];
            adj.get(prereq).add(course);
        }

        int[] vis = new int[numCourses];
        int[] dfsVis = new int[numCourses];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < numCourses; i++) {
            if (vis[i] == 0) {
                if (dfs(i, adj, vis, dfsVis, st)) {
                    return new int[0]; // cycle found -> impossible to finish
                }
            }
        }

        // Pop from stack to get the valid course ordering
        int[] order = new int[numCourses];
        int idx = 0;
        while (!st.isEmpty()) {
            order[idx++] = st.pop();
        }
        return order;
    }

    // Returns true if a cycle is detected, false otherwise
    private boolean dfs(int curr, ArrayList<ArrayList<Integer>> adj, int[] vis, int[] dfsVis, Stack<Integer> st) {
        vis[curr] = 1;
        dfsVis[curr] = 1;

        for (int node : adj.get(curr)) {
            if (vis[node] == 0) {
                if (dfs(node, adj, vis, dfsVis, st)) {
                    return true;
                }
            } else if (dfsVis[node] == 1) {
                return true; // back edge to active path -> cycle found!
            }
        }

        dfsVis[curr] = 0; // backtrack: remove from active path
        st.push(curr);    // push after all dependent courses are processed
        return false;
    }
}