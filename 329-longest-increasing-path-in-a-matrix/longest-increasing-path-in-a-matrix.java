class Solution {
    int[][] dp;
    public int longestIncreasingPath(int[][] matrix) {
        if(matrix == null || matrix.length == 0){
            return 0;
        }
        int m = matrix.length;
        int n = matrix[0].length;
        dp = new int[m][n];
        int ans = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                ans = Math.max(ans, dfs(matrix, i, j));
            }
        }
        return ans;
    }
    private int dfs(int[][] matrix, int r, int c){
        int m = matrix.length;
        int n = matrix[0].length;

        if(dp[r][c] != 0){
            return dp[r][c];
        }
        dp[r][c] = 1;

        if(r+1 < m && matrix[r+1][c] > matrix[r][c]){
            dp[r][c] = Math.max(dp[r][c], 1+dfs(matrix, r+1, c));
        }
        if(r-1 >= 0 && matrix[r-1][c] > matrix[r][c]){
            dp[r][c] = Math.max(dp[r][c], 1+dfs(matrix, r-1, c));
        }
        if(c+1 < n && matrix[r][c+1] > matrix[r][c]){
            dp[r][c] = Math.max(dp[r][c], 1+dfs(matrix, r, c+1));
        }
        if(c-1 >= 0 && matrix[r][c-1] > matrix[r][c]){
            dp[r][c] = Math.max(dp[r][c], 1+dfs(matrix, r, c-1));
        }
        return dp[r][c];
    }
}