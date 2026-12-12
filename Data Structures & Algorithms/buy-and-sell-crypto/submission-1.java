class Solution {
    public int maxProfit(int[] prices) {
        int max_profit = 0;
        int costPrice = prices[0];
        for (int i = 1; i < prices.length; i++) {
            int currProfit = prices[i] - costPrice;
            max_profit = Math.max(max_profit, currProfit);
            if (currProfit < 0) {
                costPrice = prices[i];
            }
        }
        return max_profit;
    }
}
