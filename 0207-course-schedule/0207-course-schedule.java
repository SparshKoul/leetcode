
class Solution {
    //- LeetCode 207 canFinish() → cycle means false.
// GFG isCyclic() → cycle means true.

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        // Build directed graph
        for (int i = 0; i < prerequisites.length; i++) {

            int a = prerequisites[i][0];

            int b = prerequisites[i][1];

            graph.get(b).add(a);
        }

        boolean vis[] = new boolean[numCourses];
        boolean pathVis[] = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {

            if (!vis[i]) {

                if (dfs(i, graph, vis, pathVis)) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean dfs(int curr, List<List<Integer>> graph,
            boolean vis[], boolean pathVis[]) {

        vis[curr] = true;
        pathVis[curr] = true;

        for (int neighbour : graph.get(curr)) {

            if (!vis[neighbour]) {

                if (dfs(neighbour, graph, vis, pathVis)) {
                    return true;
                }

            } else if (pathVis[neighbour]) {// if vis and path also true = cycle 
                return true;
            }
        }
        //if no issue then backtrack with path marked as false as we go bacl 
        pathVis[curr] = false;

        return false;
    }
}
