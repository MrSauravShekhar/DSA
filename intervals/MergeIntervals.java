// Reconstructed from practice notes. Run with assertions enabled (java -ea).
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// https://leetcode.com/problems/merge-intervals/
// Sort the input by start time. O(n log n) time and O(n) space.
public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(row -> row[0]));
        List<int[]> result = new ArrayList<>();
        int curr = 0;
        while (curr < intervals.length) {
            int left = intervals[curr][0];
            int right = intervals[curr][1];
            curr++;
            while (curr < intervals.length && right >= intervals[curr][0]) {
                right = Math.max(right, intervals[curr][1]);
                curr++;
            }
            result.add(new int[]{left, right});
        }
        return result.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        var solver = new MergeIntervals();
        int[][] values = {{8, 9}, {1, 4}, {2, 3}, {4, 7}};
        assert Arrays.deepEquals(solver.merge(values), new int[][]{{1, 7}, {8, 9}});
        assert solver.merge(new int[0][]).length == 0;
    }
}
