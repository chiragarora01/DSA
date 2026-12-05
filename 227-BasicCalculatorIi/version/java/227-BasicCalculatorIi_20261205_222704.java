// Last updated: 5/12/2026, 10:27:04 pm
class Solution {
    public int calculate(String s) {

        Deque<Integer> stack = new ArrayDeque<>();

        s = s.replaceAll("\\s+","");
        int index = 0;
        int num = 0;
        char op = '+';
        while(index < s.length()){
            char ch = s.charAt(index);

            if(Character.isDigit(ch)){
                num = num*10 + (ch-'0');
            }
            if(!Character.isDigit(ch) || index == s.length()-1){
                if(op == '+'){
                    stack.push(num);
                }
                else if(op == '-'){
                    stack.push(-num);
                }
                else if(op == '*'){
                    stack.push(stack.pop()*num);
                }
                else{
                    stack.push(stack.pop()/num);
                }
                op = ch;
                num = 0;
            }
            index++;
        }

        int sum = 0;
        while(!stack.isEmpty()){
            sum += stack.pop();
        }
        return sum;
    }
}