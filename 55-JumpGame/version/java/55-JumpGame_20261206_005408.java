// Last updated: 6/12/2026, 12:54:08 am
class Solution {
    public boolean canJump(int[] nums) {

        int farthest = 0;

        for(int i=0;i<nums.length;i++){
            if(i>farthest)
                return false;

            farthest = Math.max(farthest,i+nums[i]);

            if(farthest>nums.length-1)
                return true;
        }
        return true;
    }
}