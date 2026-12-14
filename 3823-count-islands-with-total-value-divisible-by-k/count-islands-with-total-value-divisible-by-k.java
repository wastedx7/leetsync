class Solution {
    public int countIslands(int[][] grid, int k) {
        if(grid == null || grid.length == 0){
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;

        int count = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] != 0){
                    if(dfs(grid, i, j) % (long) k == 0){
                    count++;
                    }
                }
            }
        }

        return count;
    }
    private long dfs(int[][] grid, int r, int c){
        int m = grid.length;
        int n = grid[0].length;

        if(r < 0 || r >= m || c < 0 || c >= n || grid[r][c] == 0){
            return 0;
        }
        long value = grid[r][c];
        grid[r][c] = 0;

        return value
        + dfs(grid, r+1, c) 
        + dfs(grid, r-1, c) 
        + dfs(grid, r, c+1) 
        + dfs(grid, r, c-1);
    }
}