// Last updated: 28/11/2026, 8:00:41 pm
class Solution {
    public boolean isPalindrome(String s) {

        String cleaned  = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        
        int i=0;
        int j=cleaned.length()-1;

        while(j>i){
            if(cleaned.charAt(j)!=cleaned.charAt(i)){
                return false;
            }
            j--;
            i++;
        }
        return true;
    }
}