


class Solution {
    public boolean canAttendMeetings(List<Main.Interval> intervals) {

        // Step 1: Sort meetings by start time
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        // Step 2: Compare consecutive meetings
        for (int i = 1; i < intervals.size(); i++) {

            Main.Interval previous = intervals.get(i - 1);
            Main.Interval current = intervals.get(i);

            // Step 3: Check if meetings overlap
            if (previous.end > current.start) {
                return false;
            }
        }

        // No overlapping meetings
        return true;
    }
}
