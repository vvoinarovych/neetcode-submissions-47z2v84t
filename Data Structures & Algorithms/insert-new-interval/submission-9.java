class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int id = 0;
        List<int[]> result = new ArrayList<>();
        while(id < n && newInterval[0] > intervals[id][1]){
            result.add(intervals[id]);
            id++;
        }

        while(id < n && newInterval[1] >= intervals[id][0]){
            newInterval[0] = Math.min(newInterval[0], intervals[id][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[id][1]);
            id++;
        }
        result.add(newInterval);

        while(id < n){
            result.add(intervals[id]);
            id++;
        }
        return result.toArray(new int[result.size()][2]);
    }
}
