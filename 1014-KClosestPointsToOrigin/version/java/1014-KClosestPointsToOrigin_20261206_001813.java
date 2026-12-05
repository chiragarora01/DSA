// Last updated: 6/12/2026, 12:18:13 am
class Solution {
    public int[][] kClosest(int[][] x, int k) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(b[0],a[0]));

        for(int i=0;i<x.length;i++){
            int distance = x[i][0]*x[i][0] + x[i][1]*x[i][1];

            pq.offer(new int[]{distance,i});

            if(pq.size()>k){
                pq.poll();
            }   
        }

        int[][] ans = new int[k][2];

        for (int i = 0; i < k; i++) {
            int[] top = pq.poll();
            int index = top[1];
            ans[i] = x[index];
        }

        return ans;
    }
}