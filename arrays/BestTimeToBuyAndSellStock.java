// Reconstructed from practice notes. Run with assertions enabled (java -ea).
// https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
// O(n) time and O(1) space.
public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(price, minPrice);
            int currProfit = price - minPrice;
            maxProfit = Math.max(maxProfit, currProfit);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        var solver = new BestTimeToBuyAndSellStock();
        assert solver.maxProfit(new int[]{7, 1, 5, 3, 6, 4}) == 5;
        assert solver.maxProfit(new int[]{7, 6, 4, 3, 1}) == 0;
    }
}
