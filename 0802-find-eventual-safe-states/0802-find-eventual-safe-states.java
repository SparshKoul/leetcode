class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n =graph.length;


        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            rev.add(new ArrayList<>());
        }

        int indegree[] = new int[n];

        // reverse graph 
        for (int i = 0; i < n; i++) {
            for (int j : graph[i]) {

                rev.get(j).add(i);
                indegree[i]++;
            }
        }


        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> ans= new ArrayList<>();

        for(int i=0;i<n;i++){
            if(indegree[i] ==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.remove();
           

            ans.add(node);
            for(int neighbour :rev.get(node)){
                indegree[neighbour]--;

                if(indegree[neighbour] ==0){
                    q.add(neighbour);
                }
            }
        }


        Collections.sort(ans);
        return ans;


    }
}