//brute force approach

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> result = new ArrayList<>();

        result.add(newInterval);

        for (int[] interval : intervals) {
            result.add(interval);
        }

        result.sort((a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for (int[] interval : result) {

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

        return merged.toArray(new int[merged.size()][]);
    }
}
