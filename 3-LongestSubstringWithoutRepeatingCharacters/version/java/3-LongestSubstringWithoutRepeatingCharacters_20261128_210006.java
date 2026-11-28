// Last updated: 28/11/2026, 9:00:06 pm
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> se = new HashSet<>();
        int start=0;
        int res=0;
        int curr=0;
        for(int i=0;i<s.length();i++){
                while(se.contains(s.charAt(i))){
                    se.remove(s.charAt(start++));
                }
                se.add(s.charAt(i));
                res = Math.max(res,i-start+1);
            
        }
        return res;
    }
}