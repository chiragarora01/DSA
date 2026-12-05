// Last updated: 5/12/2026, 9:26:56 pm
class Solution {
    public String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        int index=0;
        while(index<s.length()){
            char ch = s.charAt(index);
            if(!sb.isEmpty() && sb.charAt(sb.length()-1)==ch){
                sb.deleteCharAt(sb.length()-1);
            }else{
                sb.append(ch);
            }
            index++;
        }
        return sb.toString();
    }
}