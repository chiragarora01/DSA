// Last updated: 7/12/2026, 4:15:50 pm
class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        DSU dsu = new DSU(edges.length);

        for(int[] x: edges){
            if(!dsu.union(x[0],x[1])){
                return x;
            }
        }
        return new int[2];
    }

    class DSU{
        private int[] parent;

        public DSU(int n){
            this.parent = new int[n+1];

            for(int i=0;i<n;i++){
                parent[i]=i;
            }

        }

        public boolean union(int x,int y){
            int a = find(x);
            int b = find(y);

            if(a==b) return false;

            parent[a] = b;
            return true;

        }

        public int find(int x){
            if (parent[x]==x) return x;
            return parent[x] = find(parent[x]);
        }
    }
}