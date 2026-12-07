// Last updated: 7/12/2026, 1:31:37 pm
class Solution {
    public int orangesRotting(int[][] grid) {

        int row = grid.length;
        int col = grid[0].length;
        int fresh=0;
        int min=0;
        Queue<int[]> q = new ArrayDeque<>();

        int[][] direction = new int[][]{
            {0,1},
            {1,0},
            {0,-1},
            {-1,0}
        };

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j]==1)
                    fresh++;
                else if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }

            }
        }

        while(!q.isEmpty() && fresh>0){
                int size = q.size();
    for(int k=0;k<size;k++){

            int[] current  = q.poll();
            int currentRow = current[0];
            int currentCol = current[1];

            for(int i=0;i<direction.length;i++){
                int nRow = currentRow + direction[i][0];
                int nCol = currentCol + direction[i][1];

                if(valid(nRow,nCol,grid) && grid[nRow][nCol]==1){
                    fresh--;
                    grid[nRow][nCol]=2;
                    q.offer(new int[]{nRow,nCol});
                }
            }
    }
            min++;
        }
        return fresh==0? min: -1;
    }

    private boolean valid(int row,int col, int[][] grid){
        return row>=0 && col>=0 && row <grid.length && col<grid[0].length; 
    }
}