// Last updated: 7/12/2026, 5:34:01 pm
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        List<List<Integer>> graph =  new ArrayList<>();
        List<Integer> ans =  new ArrayList<>();
        int n= numCourses; // CHANGED: was prerequisites.length

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }

        int[] inDegree = new int[n];
        for(int i=0;i<prerequisites.length;i++){ // CHANGED: loop over edges, not n
            int course = prerequisites[i][0];
            int pre =  prerequisites[i][1];

            graph.get(pre).add(course); // CHANGED: was graph.get(course).add(pre)
            inDegree[course]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for(int i=0;i<n;i++){ // CHANGED: was for(int x:inDegree), x was count not course id
            if(inDegree[i]==0){
                q.offer(i);
                ans.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();

            for(int x: graph.get(node)){
                inDegree[x]--;
                if (inDegree[x] == 0) {
                ans.add(x);
                q.offer(x);
            }
            }
        }

        if(ans.size()!=n) return new int[0]; // CHANGED: added cycle check

   int[] primitiveArray = ans.stream()
                           .mapToInt(Integer::intValue)
                           .toArray();

        return primitiveArray;
        
    }
}