// Last updated: 9/12/2026, 1:04:37 am
class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        int[] arr = new int[k];

        arr[0]=1;
        int sum=0;
        int ans=0;

        for(int x:nums){

            sum = ((x+sum)%k + k)%k;

            ans+= arr[sum];
            arr[sum]++;
        }

        return ans;
        
    }
}