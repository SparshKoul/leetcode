class Solution {

    public void dfs(char[][] grid, int row , int col){
        //any of the benth cond saatisife the tha particular dfs wont be applied end fxn
        if(row<0 || row >=grid.length || col <0 || col >=grid[0].length || grid[row][col] == '0'){
            return ;
        }

        //dfs applies as we come down so mark it
        grid[row][col] ='0'; //visited;
        dfs(grid, row,col-1);
        dfs(grid, row-1,col);
        dfs(grid, row,col+1);
        dfs(grid, row+1,col);

        

    }
    public int numIslands(char[][] grid) {
        int count =0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == '1'){
                    
                    dfs(grid,i ,j);
                    count++;
                }
            }
        }
        return count;
    }
}