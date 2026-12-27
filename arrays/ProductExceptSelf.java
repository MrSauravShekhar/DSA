// Reconstructed from practice notes. Run with assertions enabled (java -ea).
import java.util.Arrays;

// https://leetcode.com/problems/product-of-array-except-self/
// O(n) time and O(n) auxiliary space for prefix and suffix products.
public class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] leftProduct = new int[n];
        int[] rightProduct = new int[n];
        int[] result = new int[n];
        int left = 1, right = 1;
        for (int i = 0; i < n; i++) {
            left *= nums[i];
            right *= nums[n - 1 - i];
            leftProduct[i] = left;
            rightProduct[n - 1 - i] = right;
        }
        for (int i = 0; i < n; i++) {
            int before = i == 0 ? 1 : leftProduct[i - 1];
            int after = i == n - 1 ? 1 : rightProduct[i + 1];
            result[i] = before * after;
        }
        return result;
    }

    public static void main(String[] args) {
        var solver = new ProductExceptSelf();
        assert Arrays.equals(solver.productExceptSelf(new int[]{1, 2, 3, 4}), new int[]{24, 12, 8, 6});
        assert Arrays.equals(solver.productExceptSelf(new int[]{2, 0, 3}), new int[]{0, 6, 0});
        assert Arrays.equals(solver.productExceptSelf(new int[]{0, 0}), new int[]{0, 0});
    }
}
