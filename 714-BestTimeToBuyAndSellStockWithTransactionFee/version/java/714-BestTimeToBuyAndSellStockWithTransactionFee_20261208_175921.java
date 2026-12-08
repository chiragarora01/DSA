// Last updated: 8/12/2026, 5:59:21 pm
class Solution {
    public int maxProfit(int[] prices, int fee) {
        Integer dp[][] = new Integer[prices.length][2];

        return solve(0,0,fee,dp,prices);
        
    }

    private int solve(int curr,int holding,int fee,Integer[][] dp, int[] prices){
        if (curr == prices.length) {

            // No further profit if nothing is held
            // Ending with unsold stock is not desired
            return holding == 0 ? 0 : -1_000_000_000;
        }

        if (dp[curr][holding] != null) {

            return dp[curr][holding];
        }

        int skip = solve(curr+1,holding,fee,dp,prices);

        int act;
        
        if(holding==0){

            act = -prices[curr]+ solve(curr+1,1,fee,dp,prices);

        } else{

            act = prices[curr] - fee + solve(curr+1,0,fee,dp,prices);
        }

        return dp[curr][holding] = Math.max(act,skip);

    }
}