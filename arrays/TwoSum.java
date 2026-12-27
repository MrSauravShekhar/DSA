// Reconstructed from practice notes. Run with assertions enabled (java -ea).
import java.util.HashMap;
import java.util.Map;

// https://leetcode.com/problems/two-sum/
// Expected O(n) time and O(n) space.
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> elemMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int req = target - nums[i];
            if (elemMap.containsKey(req)) {
                return new int[]{elemMap.get(req), i};
            }
            elemMap.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        TwoSum solver = new TwoSum();
        assert java.util.Arrays.equals(solver.twoSum(new int[]{3, 3}, 6), new int[]{0, 1});
        assert solver.twoSum(new int[]{3}, 6).length == 0;
    }
}
