class Solution {
    public int numIslands(char[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length == 0){
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == '1'){
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }
    private void dfs(char[][] grid, int m, int n){
        if(m < 0 || n < 0 || m >= grid.length || n >= grid[0].length || 
        grid[m][n] != '1'){
            return;
        }
        grid[m][n] = '0';

        dfs(grid, m+1, n);
        dfs(grid, m, n+1);
        dfs(grid, m-1, n);
        dfs(grid, m, n-1);
    }
}