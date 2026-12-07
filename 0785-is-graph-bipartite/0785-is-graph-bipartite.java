class Solution {
    // 1 and 2 as red blue
    public boolean bfs(int[][] graph, int start, int[] color) {
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        color[start] =1;

        while(!q.isEmpty()){
            int node =q.remove();

            for(int neighbour: graph[node]){
                if (color[neighbour] == 0) {
                    color[neighbour] = 3-color[node];
                    //3 - AS WE WANT TO ALTERNATE BETWEEN 1 AND 2, 3-1=2, 3-2=1.
                    q.add(neighbour);
                } else if (color[neighbour] == color[node]) {
                    return false;
                }
            }
        }
        return true;

    }

    public boolean isBipartite(int[][] graph) {

        int n = graph.length;
        int[] color = new int[n];

        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                if (!bfs(graph, i, color)) {
                    return false;
                }
            }
        }

        return true;

    }
}