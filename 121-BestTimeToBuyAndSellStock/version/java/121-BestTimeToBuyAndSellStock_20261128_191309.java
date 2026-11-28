// Last updated: 28/11/2026, 7:13:09 pm
class Solution {
    public int maxProfit(int[] prices) {
        int low = prices[0];
        int res = 0;

        for(int i=1;i<prices.length;i++){
            int gain = prices[i]-low;

            if(gain>=res){
                res=gain;
            }else{
                low = Math.min(low,prices[i]);
            }
        }
        return res;
    }
}