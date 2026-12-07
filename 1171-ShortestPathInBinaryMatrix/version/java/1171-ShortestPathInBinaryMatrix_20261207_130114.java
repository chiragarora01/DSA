// Last updated: 7/12/2026, 1:01:14 pm
class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {

        if(grid[0][0]==1) return -1;

        Queue<int[]> q = new ArrayDeque<>();
        int[][] direction = new int [][]{
            {0,1},
            {1,0},
            {0,-1},
            {-1,0},
            {1,1},
            {-1,-1},
            {1,-1},
            {-1,1}
        };

        q.offer(new int[]{0,0});
        grid[0][0]=1;

        while(!q.isEmpty()){
            int[] current = q.poll();
            int row = current[0];
            int col = current[1];

            if(row == grid.length-1 && col == grid[0].length-1){
                return grid[row][col];
            }

            for(int i=0;i<direction.length;i++){
                int nr = row+direction[i][0];
                int nc = col+direction[i][1];
                if(valid(nr,nc,grid) && grid[nr][nc]==0){
                    grid[nr][nc] = grid[row][col]+1;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
        return -1;
    }

    private boolean valid(int row,int col,int[][] grid){
        return row>=0 && row<grid.length && col>=0 && col<grid[0].length;
    }
}