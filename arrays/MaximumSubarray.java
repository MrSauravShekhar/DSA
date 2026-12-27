// Reconstructed from practice notes. Run with assertions enabled (java -ea).
// https://leetcode.com/problems/maximum-subarray/
// Kadane's algorithm on a nonempty array. O(n) time and O(1) space.
public class MaximumSubarray {
    public int maxSubArray(int[] nums) {
        int current = nums[0];
        int maxSum = current;
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i], current + nums[i]);
            maxSum = Math.max(maxSum, current);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        var solver = new MaximumSubarray();
        assert solver.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6;
        assert solver.maxSubArray(new int[]{-8, -1, -7}) == -1;
    }
}
