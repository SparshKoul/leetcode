class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {

        ArrayList<ArrayList<ArrayList<Double>>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            double prob = succProb[i];

            ArrayList<Double> a = new ArrayList<>();
            a.add((double) v);
            a.add(prob);

            adj.get(u).add(a);

            ArrayList<Double> b = new ArrayList<>();
            b.add((double) u);
            b.add(prob);

            adj.get(v).add(b);
        }

        // Dijkstra-like maximum probability
        double[] dist = new double[n];

        PriorityQueue<double[]> q = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));

        dist[start] = 1.0;
        q.add(new double[] { start, 1.0 });

        while (!q.isEmpty()) {

            double[] top = q.poll();

            int node = (int) top[0];
            double p = top[1];

            if (p < dist[node]) {// bad p as we need more better prob
                continue;
            }

            for (ArrayList<Double> neighbour : adj.get(node)) {
                int adjNode = neighbour.get(0).intValue();
                double prob = neighbour.get(1);



                if(p *prob >dist[adjNode]){//good cond 
                    dist[adjNode] = p *prob;
                    q.add(new double[]{adjNode,dist[adjNode]});
                }
            }
        }

        return dist[end];

    }
}