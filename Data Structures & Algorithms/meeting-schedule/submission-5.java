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
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,  (a,b) -> a.start - b.start);
        // for (int i = 0;  i < intervals.size() ; i++) {
        //     System.out.println(intervals.get(i).start);
        // }
        if (intervals.size() == 0) return true;
        int st = intervals.get(0).start;
        int ed = intervals.get(0).end;
        for (int i = 1;  i < intervals.size() ; i++) {
            if (intervals.get(i).start < ed) {
                return false;
            }
            st = intervals.get(i).start;
            ed = Math.max(ed,  intervals.get(i).end);
        }

        return true;

    }
}
