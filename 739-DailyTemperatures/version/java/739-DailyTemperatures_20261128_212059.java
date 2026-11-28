// Last updated: 28/11/2026, 9:20:59 pm
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length ];
        Stack<Integer> stk = new Stack<>();
            stk.add(0);

        for(int i=1;i<temperatures.length;i++){
            while(!stk.empty() && temperatures[i]> temperatures[stk.peek()]){
                int curr = stk.pop();
                ans[curr] = i- curr;
            }
                stk.add(i);
        }
       
        return ans;
    }
}