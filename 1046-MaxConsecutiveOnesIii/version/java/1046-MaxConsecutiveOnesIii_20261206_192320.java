// Last updated: 6/12/2026, 7:23:20 pm
class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0,j=0,count=0,maxCount=0;

        while(j<nums.length){

            if(nums[j]==1){
                count++;
            }
            else if(nums[j]==0 && k>0){
                k--;
                count++;
            } else{
                while(k==0){
                    if(nums[i]==1){
                        count--;
                    }else{
                        k++;
                        count--;
                    }
                    i++;
                }
                k--;      // Consume the available flip
                count++;  // Account for incoming zero
            }

            maxCount = Math.max(maxCount,count);
            j++;
        }
        return maxCount;
    }
}