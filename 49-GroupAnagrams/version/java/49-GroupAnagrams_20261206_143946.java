// Last updated: 6/12/2026, 2:39:46 pm
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s : strs){

            char[] ch = s.toCharArray();
            Arrays.sort(ch);
            String key = new String(ch);

            map.computeIfAbsent(key, k-> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
        
    }
}