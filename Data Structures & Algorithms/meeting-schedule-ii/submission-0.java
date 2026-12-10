


class Solution {
    public int minMeetingRooms(List<Main.Interval> intervals) {

        // Step 1: Sort meetings by start time
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        // Step 2: Create Min Heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Step 3: Traverse meetings
        for (Main.Interval meeting : intervals) {

            // Step 4: Check if room is available
            if (!minHeap.isEmpty() && minHeap.peek() <= meeting.start) {
                minHeap.poll();
            }

            // Step 5: Add current meeting's end time
            minHeap.add(meeting.end);
        }

        // Step 6: Return minimum rooms
        return minHeap.size();
    }
}
