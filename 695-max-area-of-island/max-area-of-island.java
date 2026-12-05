class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int maxArea = 0;
        boolean[][] visited = new boolean[m][n];

        if(grid == null || m == 0 || n == 0){
            return 0;
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] != 0){
                    maxArea = Math.max(maxArea, dfs(grid, visited, i, j));
                }
            }
        }
        return maxArea;
    }
    private int dfs(int[][] grid, boolean[][] visited, int m, int n){
        if(grid == null || m < 0 || n < 0 || m >= grid.length || 
        n >= grid[0].length || grid[m][n] == 0 || visited[m][n]){
            return 0;
        }
        visited[m][n] = true;
        return 1 
        + dfs(grid, visited, m, n-1) 
        + dfs(grid, visited, m, n+1) 
        + dfs(grid, visited, m-1, n) 
        + dfs(grid, visited, m+1, n);
    }
}