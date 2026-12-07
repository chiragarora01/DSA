// Last updated: 7/12/2026, 3:45:44 pm
class Solution {
    public int makeConnected(int n, int[][] connections) {

        if(connections.length+1 < n) return -1;

        DSU dsu = new DSU(n);

        for(int i=0;i<connections.length;i++){
            dsu.union(connections[i][0],connections[i][1]);
        }

        return dsu.getComponents()-1;
        
    }

    class DSU{
            int[] parent;
            int[] size;
            int component;

        public DSU(int n){
            this.parent = new int[n];
            this.size = new int[n];
            this.component = n;

            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        public int find(int x){
            if(parent[x]==x){
                return x;
            }
            return parent[x]=find(parent[x]);
        }

        public boolean union(int x,int y){
            int parentA = find(x);
            int parentB = find(y);

            if(parentA==parentB) return false;

            if(size[parentA] <size[parentB]){
                int temp = parentA;
                parentA = parentB;
                parentB = temp;
            }

            size[parentA]+= size[parentB];
            parent[parentB] = parentA;
            component--;
            return true;
        }

        public int componentSize(int x){
            return size[find(x)];
        }

        public int getComponents(){
            return component;
        }
    }
}