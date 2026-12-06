// Last updated: 6/12/2026, 9:46:41 am
class Solution {
    public int jump(int[] nums) {

        int farthest =0;
        int currentEnd=0,jumps=0;


        for(int i=0;i<nums.length-1;i++){
            farthest = Math.max(farthest,i+nums[i]);
            if(i==currentEnd){
                jumps++;
                currentEnd=farthest;
            }

        }
        return jumps;
    }
}