class Solution {

    //dijk algo

    //this is wrong code 5 mistakes q is to be on int [] ..
    public int networkDelayTime(int[][] times, int n, int src) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        // Build directed graph
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : times) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[] { v, wt });
        }

        //algo

        int dist[] = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        //Queue<int[]> q = new LinkedList<>();
        PriorityQueue<int []> q =new PriorityQueue<>((a, b) -> a[1] - b[1]);

        dist[src] = 0;
        q.add(new int[] { src, 0 });
        while (!q.isEmpty()) {
            int[] top = q.remove();

            int node = top[0];
            int d = top[1];

            if (d > dist[node]) { //skip as bad cond no need to check further for it 
                continue;
            }

            for (int[] neighbour : adj.get(node)) {

                int adjnode = neighbour[0];
                int wt = neighbour[1];

                if (d + wt < dist[adjnode]) { //better cond so consider it 
                    dist[adjnode] = d + wt;

                    q.add(new int[] { adjnode, dist[adjnode] });
                }

            }
        }

        //return dist//for dijg algo finsish
        int max = 0;

        for (int i = 1; i <= n; i++) {

            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }

            max = Math.max(max, dist[i]);
        }

        return max;

    }
}