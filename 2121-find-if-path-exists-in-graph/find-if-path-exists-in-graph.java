class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visited = new boolean[n];
        
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return dfs(source, destination, adj, visited);
    }
    private boolean dfs(int src, int dest, List<List<Integer>> adj, boolean[] visited){
        if(src == dest){
            return true;
        }
        visited[src] = true;

        for(int neighbour : adj.get(src)){
            if(!visited[neighbour]){
                if(dfs(neighbour, dest, adj, visited)){
                    return true;
                }
            }
        }
        return false;
    }
}