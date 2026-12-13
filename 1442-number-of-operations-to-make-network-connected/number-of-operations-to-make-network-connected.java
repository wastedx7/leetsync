class Solution {
    int[] parent;
    int[] rank;
    int components;
    public int makeConnected(int n, int[][] connections) {
        if(connections.length < n-1){
            return -1;
        }
        parent = new int[n];
        rank = new int[n];
        components = n;

        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        for(int[] edge : connections){
            int u = edge[0];
            int v = edge[1];

            if(find(u) != find(v)){
                union(u, v);
            }
        }
        return components-1;
    }
    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private void union(int x, int y){
        int rx = find(x);
        int ry = find(y);

        if(rx == ry) return;

        components--;

        if(rank[rx] > rank[ry]){
            parent[ry] = rx;
        } else if(rank[ry] > rank[rx]){
            parent[rx] = ry;
        } else {
            parent[ry] = rx;
            rank[rx]++;
        }
    }
}