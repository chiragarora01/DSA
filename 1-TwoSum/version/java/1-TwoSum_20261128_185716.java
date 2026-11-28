// Last updated: 28/11/2026, 6:57:16 pm
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        Map<Integer,Integer> mp = new HashMap<>();
        mp.put(nums[0],0);
        for(int i=1;i<nums.length;i++){
            if (mp.get(target - nums[i]) != null) {
                res[0] = i;
                res[1] = mp.get(target-nums[i]);
                return res;
            }
            mp.put(nums[i],i);
        }
        return res;
    }
}