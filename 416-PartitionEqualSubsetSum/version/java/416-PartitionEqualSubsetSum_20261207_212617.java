// Last updated: 7/12/2026, 9:26:17 pm
class Solution {
    public boolean canPartition(int[] nums) {

        int total=0;
        for(int x: nums) total+=x;

        if(total%2!=0) return false;

        int target = total/2;

        Boolean[][] dp = new Boolean[nums.length][target+1];

        return solve(0,target,nums,dp);
    }

    private boolean solve(int x,int rem,int[] nums,Boolean[][] dp){
        if(rem==0) return true;
        if(x >= nums.length || rem < 0) return false;
        if(dp[x][rem] != null) return dp[x][rem];

        boolean take = solve(x+1,rem-nums[x],nums,dp);

        boolean skip = solve(x+1,rem,nums,dp);

        dp[x][rem] = take || skip ;
        return dp[x][rem];
    }
}