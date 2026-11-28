// Last updated: 28/11/2026, 8:10:27 pm
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0;
        int j=numbers.length-1;
        
        while(j>i){
            int curr = numbers[j]+numbers[i];

            if(curr==target)
                return new int[]{i+1,j+1};
            else if(target<curr){
                j--;
            }
            else{
                i++;
            }
        }
        return new int[]{0,0};

    }
}