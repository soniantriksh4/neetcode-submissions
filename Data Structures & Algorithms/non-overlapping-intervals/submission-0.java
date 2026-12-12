class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);//ascending mn sort krne k formula interval topic mn

        int count = 0;//
        int end = intervals[0][1];//count = 0 → abhi koi interval remove nahi hua. end = intervals[0][1] → first interval ka end store kar liya.

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] < end) {
                count++;// Agar current interval ka start, previously selected interval ke end se chhota hai, toh overlap hai.Remove kar do.
            } else {
                end = intervals[i][1];//Agar overlap nahi hai, toh current interval select kar lo aur end update kar do.Important: Common endpoint allowed hai, isliye condition < end hai, <= end nahi.
            }
        }

        return count;
    }
}