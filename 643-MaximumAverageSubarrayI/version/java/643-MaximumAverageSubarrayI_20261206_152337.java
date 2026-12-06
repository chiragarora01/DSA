// Last updated: 6/12/2026, 3:23:37 pm
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long sum =0;
        

        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        long ans=sum;
        for(int i=k;i<nums.length;i++){
            sum+=(nums[i]-nums[i-k]);
ans = Math.max(ans,sum);
            
        }
        return (double)ans/k;
    }
}