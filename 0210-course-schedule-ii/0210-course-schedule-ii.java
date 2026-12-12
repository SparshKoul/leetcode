class Solution {
    public int[] findOrder(int n, int[][] pre) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        int[] indegree = new int[n];
        

        for (int i = 0; i < pre.length; i++) {
            int a = pre[i][0], b = pre[i][1];
            //a<-b

            adj.get(b).add(a);
            indegree[a]++;
        }

        // kahn's algorithm
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }

        while (!q.isEmpty()) {

            int curr = q.remove();
            ans.add(curr);

            for (int neighbour : adj.get(curr)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                   
                }
            }
        }

        if(ans.size() != n) return new int []{};
        //!n = cycle hai 
        
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = ans.get(i);
        }
        return res;
    }

}