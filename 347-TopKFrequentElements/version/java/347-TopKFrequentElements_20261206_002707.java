// Last updated: 6/12/2026, 12:27:07 am
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(k==nums.length){
            return nums;
        }

        Map<Integer,Integer> map = new HashMap<>();

        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(map.get(a),map.get(b)));

        for(int x:map.keySet()){
            pq.offer(x);
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] ans = new int[k];

        for(int i=0;i<k;i++){
            ans[i]=pq.poll();
        }       
        return ans;
    }
}