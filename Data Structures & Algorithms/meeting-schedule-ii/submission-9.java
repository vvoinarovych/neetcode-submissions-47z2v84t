/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        List<Integer> start = new ArrayList<>();
        List<Integer> end = new ArrayList<>();

        for(Interval i : intervals){
            start.add(i.start);
            end.add(i.end);
        }
        Collections.sort(start);
        Collections.sort(end);
        int max = 0;
        int rooms = 0;

        int s = 0;
        int e = 0;

        while(s < intervals.size()){
            int st = start.get(s);
            int ed = end.get(e);
            if(st < ed){
                rooms++;
                s++;
            }else{
                rooms--;
                e++;
            }
            max = Math.max(max, rooms);
        }
        return max;
    }
}
