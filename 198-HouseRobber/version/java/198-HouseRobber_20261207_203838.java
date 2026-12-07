// Last updated: 7/12/2026, 8:38:38 pm
class Solution {
    public int rob(int[] nums) {

        int[] dp = new int[nums.length];

        Arrays.fill(dp,-1);

        return Math.max(solve(0,nums.length, dp,nums),solve(1,nums.length, dp,nums));
        
    }

    private int solve(int index, int len, int[] dp ,int[] nums){
        if(index>=len) return 0;

        if(dp[index]!=-1) return dp[index];

        dp[index] = nums[index] + Math.max(solve(index+2,nums.length, dp,nums),solve(index+3,nums.length, dp,nums));

        return dp[index];
    }

    
}