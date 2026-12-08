// Last updated: 8/12/2026, 2:33:27 pm
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        /**
        lastIndex  -1        stack 76  72  
        
        
        
         */

        Deque<Integer> dq = new ArrayDeque<>(); //stores index
        int[] ans  = new int[temperatures.length];

        for(int i= temperatures.length-1;i>=0;i--){

            while(!dq.isEmpty() && temperatures[i] >= temperatures[dq.peek()] ) dq.pop();

            ans[i] = dq.isEmpty()? 0: (dq.peek()-i);

            dq.push(i);
        }

        return ans;
        
    }
}