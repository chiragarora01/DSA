// Last updated: 8/12/2026, 5:30:14 pm
class Solution {
    int[] dp;
    public int rob(int[] nums) {

        int n= nums.length;
        if(n==1) return nums[0];
        dp = new int[n];
        Arrays.fill(dp,-1);
        int a = solve(0,n-2,nums);
        Arrays.fill(dp,-1);
        
        int b = solve(1,n-1,nums);
        return Math.max(a,b);
    }

    private int solve(int i,int j,int[] nums){
        if(i>j) return 0;

        if(dp[i]!=-1) return dp[i];
        int rob = nums[i] + solve(i+2,j,nums);
        int skip = solve(i+1,j,nums);

        return dp[i] = Math.max(rob,skip);
    }
}