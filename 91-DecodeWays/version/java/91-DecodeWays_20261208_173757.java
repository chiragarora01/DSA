// Last updated: 8/12/2026, 5:37:57 pm
class Solution {
    public int numDecodings(String s) {

        Integer[] dp = new Integer[s.length()];

        return solve(0, s, dp);
        
    }

    private int solve(int i,String s, Integer[] dp){
        if(i==s.length()) return 1;

        if (s.charAt(i) == '0') return 0;

        if(dp[i]!=null) return dp[i];

        int way = solve(i+1,s,dp);

        if(i+1<s.length()){
            int number = (s.charAt(i)-'0')* 10 + (s.charAt(i+1)-'0');
            if(number>=10 && number <= 26){
                way+=solve(i+2,s,dp);
            }
        }
        return dp[i]=way;
    }
}