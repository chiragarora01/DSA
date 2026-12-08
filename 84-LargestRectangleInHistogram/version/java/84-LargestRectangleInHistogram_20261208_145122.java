// Last updated: 8/12/2026, 2:51:22 pm
class Solution {
    public int largestRectangleArea(int[] heights) {

        int[] prevSmaller = new int[heights.length];
        int[] nextSmaller = new int[heights.length];

        Deque<Integer> dq = new  ArrayDeque<>();

        for(int i=0;i<heights.length;i++){

            while(!dq.isEmpty() &&  heights[i] <= heights[dq.peek()]){

                dq.pop();
            }

            prevSmaller[i] = (dq.isEmpty())? -1 : dq.peek();

            dq.push(i);

        }
        
        dq.clear();

        for(int i=heights.length-1;i>=0;i--){

            while(!dq.isEmpty() &&  heights[i] <= heights[dq.peek()]){

                dq.pop();
            }

            nextSmaller[i] = (dq.isEmpty())? heights.length : dq.peek();

            dq.push(i);

        }

        int ans=0;

        for(int i=0;i<heights.length;i++){
            ans = Math.max(ans, heights[i] * (nextSmaller[i] - prevSmaller[i] - 1));
        }

        return ans;
    }
}