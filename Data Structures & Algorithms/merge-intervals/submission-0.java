

class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort by starting point
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Create result list
        List<int[]> merged = new ArrayList<>();

        // Step 3: Traverse intervals
        for (int[] interval : intervals) {

            if (merged.isEmpty()) {
                merged.add(interval);
            } 
            else {
                int[] last = merged.get(merged.size() - 1);

                if (interval[0] <= last[1]) {
                    last[1] = Math.max(last[1], interval[1]);
                } 
                else {
                    merged.add(interval);
                }
            }
        }

        // Step 4: Convert ArrayList into 2D array
        return merged.toArray(new int[merged.size()][]);
    }
}