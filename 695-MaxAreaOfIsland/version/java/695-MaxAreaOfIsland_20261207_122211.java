// Last updated: 7/12/2026, 12:22:11 pm
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int res=0;

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                    res = Math.max(res, dfs(i,j,grid));
            }
        }
        return res;
    }

    private int dfs(int row,int col,int[][] grid){
        if(row<0 || row>= grid.length || col<0 || col>= grid[0].length || grid[row][col]==0) return 0;

        grid[row][col]=0;

        return 1+ dfs(row+1,col,grid) + dfs(row-1,col,grid) +dfs(row,col+1,grid) +dfs(row,col-1,grid); 
    }
}