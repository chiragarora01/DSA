// Last updated: 28/11/2026, 7:28:57 pm
class Solution {
    public void sortColors(int[] nums) {

        int start=0;
        int mid=0;
        int end=nums.length-1;

        while(end>=mid){
            switch (nums[mid]){
                case 0:
                swap(start,mid,nums);
                    start++;
                    mid++;
                    break;
                case 1:
                    mid++;
                    
                    break;
                case 2:
                    swap(mid,end,nums);
                    end--;
                    break;
            }
        }
        
    }

    void swap(int start, int end , int[] arr){
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}