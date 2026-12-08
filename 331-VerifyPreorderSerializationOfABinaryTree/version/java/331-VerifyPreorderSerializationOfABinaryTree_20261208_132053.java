// Last updated: 8/12/2026, 1:20:53 pm
class Solution {
    public boolean isValidSerialization(String preorder) {

        int slot=1;

        for(String s: preorder.split(",")){
            if(slot==0) return false;

            if(!s.equals("#"))  slot+=2;
            slot--;
        }
        return slot==0;
    }
}