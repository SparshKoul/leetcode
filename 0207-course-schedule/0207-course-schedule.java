class Solution {
    //bfs kahans algo 
    //do kahsn algo for topological sort 
    //store in ans if list size = n then no issue if not then loop 

    //if ans.size() !=n then cycle hai
    //== hai to sort ho rha hai ie not cycle 
    public boolean canFinish(int n, int[][] pre) {

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[n];
        
        for(int i = 0; i < pre.length; i++) {
            int a = pre[i][0], b = pre[i][1];
           // a <-b

            adj.get(b).add(a);
            indegree[a]++;
        }


        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()){
            int node =q.remove();
            ans.add(node);
            for(int neighbour:adj.get(node)){
                indegree[neighbour]--;

                if(indegree[neighbour]==0){
                    q.add(neighbour);
                }
            }
        }
        return ans.size()==n;
       
    }
}
