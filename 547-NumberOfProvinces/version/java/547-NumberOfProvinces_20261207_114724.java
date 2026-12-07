// Last updated: 7/12/2026, 11:47:24 am
class Solution {
    public int findCircleNum(int[][] isConnected) {

        List<List<Integer>> graph = buildAdjacentGraph(isConnected,isConnected.length);
        int ans=0;

        boolean[] visited = new boolean[isConnected.length];
        visited[0]=false;
        for(int i=0;i<isConnected.length;i++){
            if(!visited[i]){
                ans++;
                dfs(i,graph,visited);
            }
        }
        return ans;
    }

    private void dfs(int node,List<List<Integer>> graph ,boolean[] visited){
        visited[node]=true;
        for(int i=0;i<graph.get(node).size();i++){
            if(!visited[graph.get(node).get(i)]){
                dfs(graph.get(node).get(i),graph,visited);
            }
        }
    }

    private List<List<Integer>> buildAdjacentGraph(int[][] isConnected, int n){
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j) continue;
                else if(isConnected[i][j]==1){
                    graph.get(i).add(j);
                }
            }
        }
        return graph;
    }
}