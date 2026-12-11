class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> mergedIntervals = new ArrayList<>();

        for (int[] current : intervals) {
            if (mergedIntervals.isEmpty()) {
                mergedIntervals.add(current);
            } else {
                int[] last = mergedIntervals.getLast();
                if (current[0] <= last[1]) {
                    last[1] = Math.max(last[1], current[1]);
                } else {
                    mergedIntervals.add(current);
                }
            }
        }
        return mergedIntervals.toArray(new int[mergedIntervals.size()][]);
    }
}
// [[1,4],[4,5]]