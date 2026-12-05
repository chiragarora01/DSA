// Last updated: 6/12/2026, 1:16:55 am
class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length<=1) return intervals;
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));

        int currentLeft =  intervals[0][0];
        int currentRight =  intervals[0][1];

        List<int[]> list =new ArrayList<>();

        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]>currentRight){
                list.add(new int[]{currentLeft,currentRight});
                currentLeft = intervals[i][0];
                currentRight =  intervals[i][1];
            }else{
                currentRight = Math.max(currentRight,intervals[i][1]);
            }
        }
list.add(new int[]{currentLeft, currentRight});
return list.toArray(new int[list.size()][]);
    }
}