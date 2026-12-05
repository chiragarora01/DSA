// Last updated: 5/12/2026, 10:13:07 pm
class Solution {
    public int evalRPN(String[] tokens) {

        Deque<Integer> stack = new ArrayDeque<>();
        String operators = "+-*/";
        for(String current: tokens){
            if(operators.contains(current)){
                int top  = stack.pop();
                int secondTop = stack.pop();
                if(current.equals("+"))
                    stack.push(top + secondTop);
                else if(current.equals("-")){
                    stack.push(secondTop - top );
                } else if(current.equals("*")){
                    stack.push(top * secondTop);
                }else{
                    stack.push(secondTop / top);
                }

            }else{
                stack.push(Integer.valueOf(current));
            }
        }

        return stack.pop();
        
    }
}