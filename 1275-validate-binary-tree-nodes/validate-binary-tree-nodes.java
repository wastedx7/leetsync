class Solution {
    int[] parent;
    int[] rank;

    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        parent = new int[n];
        rank = new int[n];

        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        int[] indegree = new int[n];

        for(int i=0; i<n; i++){
            int left = leftChild[i];
            int right = rightChild[i];

            if(left != -1){
                if(++indegree[left] > 1) return false;
                if(!union(i, left)) return false;
            }
            if(right != -1){
                if(++indegree[right] > 1) return false;
                if(!union(i, right)) return false;
            }
        }  
        int root = 0;
        for(int i=0; i<n; i++){
            if(indegree[i] == 0) root++;
        }
        return root == 1;  
    }
    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private boolean union(int x, int y){
        int rx = find(x);
        int ry = find(y);

        if(rx == ry) return false;

        if(rank[rx] > rank[ry]){
            parent[ry] = rx;
            rank[ry]++;
        } else{
            parent[rx] = ry;
            rank[rx]++;
        }
        return true;
    }
}