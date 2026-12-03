class Solution {
    // bfs on each and in the end check is vis is someone false if so then we cant open all rooms


    public void bfs(List<List<Integer>> rooms, boolean vis[],int startv){
        int n =rooms.size();

        Queue<Integer> q = new LinkedList<>();
        q.add(startv);
        vis[startv] = true;
        while(!q.isEmpty()){
            int curr =  q.poll();
            System.out.print(curr);
            for(int neighbour: rooms.get(curr)){
                if(!vis[neighbour]){
                    q.add(neighbour);
                    vis[neighbour] =true;
                }
            }

        }

    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n =rooms.size();
        boolean vis[] = new boolean [n];

        bfs(rooms,vis,0);

        for(boolean b :vis){
            if(b == false){
                return false;
            }
        }
        return true;

        
        
    }
}