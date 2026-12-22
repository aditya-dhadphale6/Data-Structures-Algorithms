/*
Problem: 121. Best Time to Buy and Sell Stock
Source: LeetCode https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
Difficulty: Easy | Status: Accepted
Approach: Track the minimum price so far; the best profit at each day is price - minPrice. Keep the maximum profit seen.
Complexity: Time O(n), Space O(1)
*/
class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            minPrice = Math.min(minPrice, prices[i]);
            int profit = prices[i] - minPrice;
            maxProfit = Math.max(maxProfit, profit);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        System.out.println(new BestTimeToBuyAndSellStock()
            .maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 5
    }
}
