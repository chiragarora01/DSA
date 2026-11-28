// Last updated: 28/11/2026, 7:05:09 pm
class Solution {
    public int majorityElement(int[] nums) {
        int count =1;
        int curr= 0;

        for(int i=1;i<nums.length;i++){
            if(nums[i] ==nums[curr]){
                count++;
            }
            else{
                count--;
                if(count==0){
                    count=1;
                    curr=i;
                }
            }
        }

        return nums[curr];
        
    }
}