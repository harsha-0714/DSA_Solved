class Solution {
    class UnionFind{
        int[] parent;
        UnionFind(int n){
            parent = new int[n];
            for(int i = 0;i<n;i++){
                parent[i] = i;
            }
        }
        public int find(int i){
            if(parent[i] == i) return i;
            return parent[i]=find(parent[i]);
        }
        public void union(int a , int b){
            int rootA = find(a);
            int rootB = find(b);
            if(rootA != rootB){
                parent[rootA] = rootB;
            }
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] res = new boolean[requests.length];
        for(int i = 0;i<requests.length;i++){
            int rootU = uf.find(requests[i][0]);
            int rootV = uf.find(requests[i][1]);
            if(rootU == rootV){
                res[i] = true;
                continue;
            }
            boolean canUnion = true;
            for(int[] r : restrictions){
                int rootX = uf.find(r[0]);
                int rootY = uf.find(r[1]);
                if((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)){
                    canUnion = false;
                    break;
                }
            }
            if(canUnion){
                uf.union(rootU,rootV);
                res[i] = true;
            }else{
                res[i] = false;
            }
        }
        return res;
    }
}