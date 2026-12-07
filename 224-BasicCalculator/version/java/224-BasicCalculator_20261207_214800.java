// Last updated: 7/12/2026, 9:48:00 pm
class Solution {
    public int calculate(String s) {

        s = s.replaceAll("\\s+", "");
        Deque<Integer> numStack = new ArrayDeque<>();
        int num = 0;
        int result = 0;
        int sign = 1;
        int index = 0;

        while(index < s.length()){
            char current = s.charAt(index);
            if(Character.isDigit(current)){
                num = (num * 10) + (current - '0');
            } else if(current == '+'){
                result += sign * num;
                num = 0;
                sign = 1;
            } else if(current == '-'){
                result += sign * num;
                num = 0;
                sign = -1;
            } else if(current == '('){
                numStack.push(result);
                numStack.push(sign);
                result = 0;
                sign = 1;
            } else if(current == ')'){
                result += sign * num;
                num = 0;
                result *= numStack.pop();   // sign before '('
                result += numStack.pop();   // result before '('
            }
            index++;
        }
        return result + sign * num;
    }
}