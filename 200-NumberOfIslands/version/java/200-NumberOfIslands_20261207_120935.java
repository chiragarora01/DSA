// Last updated: 7/12/2026, 12:09:35 pm
class Solution {
    public int numIslands(char[][] grid) {

        int[][] direction = new int[][]{
            {0,1},
            {1,0},
            {0,-1},
            {-1,0}
        };

        int row = grid.length;
        int col = grid[0].length;
        int count=0;

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(i,j,grid,direction);
                }
            }
        }
        return count;
        
    }

    private void dfs(int row,int col,char[][] grid,int[][] direction){
        if(row<0 || row>=grid.length) return ;
        if(col<0 || col >= grid[0].length) return ;
        if(grid[row][col]=='0') return ;

            grid[row][col]='0';
            
        for(int i=0;i<direction.length;i++){
                dfs(row+direction[i][0],col+direction[i][1],grid,direction);
            
        }
    }
}