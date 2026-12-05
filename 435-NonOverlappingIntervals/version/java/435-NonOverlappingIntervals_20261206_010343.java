// Last updated: 6/12/2026, 1:03:43 am
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));

        long lastEnd = Long.MIN_VALUE;

        int kept = 0;

        for (int[] interval : intervals) {

        if (interval[0] >= lastEnd) {

            kept++;

            lastEnd = interval[1];
        }
    }

     return intervals.length-kept;   
    }
}