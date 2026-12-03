class Solution {
    public void bfs(int [][] graph, int startv, boolean vis[]){
        int n=graph.length;
        //boolean [] vis = new boolean [n];

        Queue<Integer> q =  new LinkedList<>();
        vis[startv] =true;
        q.add(startv);
        while(!q.isEmpty()){
            int curr=q.poll();
            System.out.print(curr);

            for(int j=0;j<n;j++){
                if(graph[curr][j] ==1 && vis[j] == false){//connected and unvisited
                    q.add(j);
                    vis[j] = true;
                }

            }
        }

    }
    public int findCircleNum(int[][] graph) {
        int n = graph.length;
        int count =0;
        boolean vis[] = new boolean[n];
        for(int i=0;i<n;i++){
            if( !vis[i]){
                bfs(graph,i,vis);
                count++;
            }
        }
        return count;
        
    }
}