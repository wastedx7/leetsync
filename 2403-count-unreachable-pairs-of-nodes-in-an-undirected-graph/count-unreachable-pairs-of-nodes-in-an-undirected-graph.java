class Solution {
    int[] parent;
    int[] size;
    public long countPairs(int n, int[][] edges) {
        parent = new int[n];
        size = new int[n];

        for(int i=0; i<n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            if(find(u) != find(v)){
                union(u, v);
            }
        }
        
        long ans = 0;
        long processed = 0;

        for(int i=0; i<n; i++){
            if(parent[i] == i){
                ans += (long) size[i] * processed;
                processed += size[i];
            }
        }
        return ans;
    }
    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private void union(int x, int y){
        int rootX = find(x);
        int rootY = find(y);

        if(rootX == rootY) return;

        if(size[rootX] > size[rootY]){
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        } else {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        }
    }
}