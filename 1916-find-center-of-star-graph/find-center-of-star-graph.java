class Solution {
    public int findCenter(int[][] edges) {
        boolean[] visited = new boolean[edges.length+2];
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            
            if(visited[u]) return u;
            if(visited[v]) return v;

            visited[u] = visited[v] = true;
        }
        return -1;
    }
}