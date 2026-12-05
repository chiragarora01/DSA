// Last updated: 5/12/2026, 11:38:44 pm
class Solution {
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int x:nums){
            pq.offer(x);
        }

        long ans =0;

        while(k>0){
            long max = pq.poll();
            ans+= max;

            pq.offer((int)Math.ceil(max/3.0));
            k--;
        }
        return ans;
    }
}