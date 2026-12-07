// Last updated: 7/12/2026, 5:43:03 pm
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for(int i=0;i<n;i++){
            if(color[i]!=-1) continue;

            color[i]=0;
            Queue<Integer> q = new ArrayDeque<>();
            q.offer(i);

            while(!q.isEmpty()){
                int node = q.poll();

                for(int next : graph[node]){
                    if(color[next]==-1){
                        color[next] = 1 - color[node];
                        q.offer(next);
                    } else if(color[next]==color[node]){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}