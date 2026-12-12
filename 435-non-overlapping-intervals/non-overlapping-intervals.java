class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int c=0;
        int pe=intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int st=intervals[i][0];
            int end=intervals[i][1];
            if(pe>st){
                c++;
            }
            else pe=end;
        }
        return c;
    }
}