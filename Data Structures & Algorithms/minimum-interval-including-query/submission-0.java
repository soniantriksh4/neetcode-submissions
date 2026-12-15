


class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int n = queries.length;
        int[][] sortedQueries = new int[n][2];

        for (int i = 0; i < n; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        Arrays.sort(sortedQueries, (a, b) -> a[0] - b[0]);

        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        int i = 0;

        for (int[] q : sortedQueries) {

            int query = q[0];
            int originalIndex = q[1];

            while (i < intervals.length &&
                   intervals[i][0] <= query) {

                int start = intervals[i][0];
                int end = intervals[i][1];
                int length = end - start + 1;

                pq.offer(new int[]{length, end});
                i++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < query) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                ans[originalIndex] = pq.peek()[0];
            }
        }

        return ans;
    }
}
