// Last updated: 5/12/2026, 11:49:08 pm
class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int totalSum =0;
        for(int x: piles){
            pq.offer(x);
            totalSum+=x;
        }

        while(k>0){
            int max = pq.poll();
            int toRemove = (int)Math.floor(max/2.0);
            totalSum-=toRemove;

            pq.offer(max - toRemove);
            k--;

        }
        return totalSum;
    }
}