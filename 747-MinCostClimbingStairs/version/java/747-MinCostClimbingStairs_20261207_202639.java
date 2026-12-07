// Last updated: 7/12/2026, 8:26:39 pm
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        Arrays.fill(dp, -1);

        return Math.min(solve(0,cost.length,cost,dp), solve(1,cost.length,cost,dp));
    }

    public int solve(int current,int len,int[] cost,int[] dp){
        if(current>=len) return 0;
        if(dp[current]!=-1) return dp[current];

        dp[current] = cost[current] + Math.min( solve(current+1,len,cost,dp),solve(current+2,len,cost,dp));

        return dp[current];
    }
}