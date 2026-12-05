// Last updated: 5/12/2026, 9:55:48 pm
class Solution {
    public String simplifyPath(String path) {
        
        String[] arr = path.split("/");
        Deque<String> dq = new ArrayDeque();

        for(String s: arr){
            if(s.equals("..")){
                if (!dq.isEmpty()) dq.pop();
            } else if (s.equals(".") || s.equals("")){
                //do nothing
            } else {
                dq.push(s);
            }
        }

                StringBuilder sb = new StringBuilder();
        Iterator<String> it = dq.descendingIterator();
        while (it.hasNext()) {
            sb.append("/").append(it.next());
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }
}