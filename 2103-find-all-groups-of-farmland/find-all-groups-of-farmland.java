class Solution {
    List<int[]> result;

    int minX;
    int minY;
    int maxX;
    int maxY;

    public int[][] findFarmland(int[][] land) {
        result = new ArrayList<>();
        if(land == null) return new int[][]{{-1}};

        int m = land.length;
        int n = land[0].length;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(land[i][j] == 1){

                    minX = Integer.MAX_VALUE;
                    minY = Integer.MAX_VALUE;
                    maxX = Integer.MIN_VALUE;
                    maxY = Integer.MIN_VALUE;

                    dfs(land, i, j);
                    result.add(new int[] {minX, minY, maxX, maxY});
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
    private void dfs(int[][] land, int r, int c){
        int m = land.length;
        int n = land[0].length;

        if(r < 0 || r >= m || c < 0 || c >= n || land[r][c] == 0){
            return;
        }

        minX = Math.min(r, minX);
        minY = Math.min(c, minY);
        maxX = Math.max(r, maxX);
        maxY = Math.max(c, maxY);

        land[r][c] = 0;

        dfs(land, r+1, c);
        // dfs(land, r-1, c);
        dfs(land, r, c+1);
        // dfs(land, r, c-1);
    }
}