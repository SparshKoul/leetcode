class Solution {

    //need not to do that count >0 thing as what if some s and d are of same graph rather then  diff,

    public boolean  bfs(int source, int destination, List<List<Integer>> graph, int n, boolean vis[]){
       
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        vis[source] =true;

        while(!q.isEmpty()){
            int curr=q.poll();
            System.out.print(curr);
            if(curr== destination){
                return true;
            }

            for (int neighbour : graph.get(curr)) {
                if (!vis[neighbour]) {
                    q.add(neighbour);
                    vis[neighbour] = true;
                }
            }

        }

            return false;
    }

    private List<List<Integer>> buildGraph(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        return adj;
    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        boolean vis[] = new boolean [n];
        


        List<List<Integer>> adj = buildGraph(n, edges);
        return bfs(source, destination,adj,n,vis);
    }
}