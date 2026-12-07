class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> list = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            int currentStart = intervals[i][0];
            int currentEnd = intervals[i][1];

            if (currentStart <= end) {       //overlap
                end = Math.max(end, currentEnd);
            } 
            else {            // NO overlap
                list.add(new int[]{start, end});
                start = currentStart;
                end = currentEnd;
            }
            
        }

        list.add(new int[]{start, end}); //list = [[1,6], [8,10]]

        return list.toArray(new int[list.size()][]);//ans = [[1,6], [8,10]]
    }
}