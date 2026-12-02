class Solution {
    public int maxProfit(int[] prices) {
        int max_profit = 0;
        int curr_price = Integer.MAX_VALUE;

        for(int i = 0; i < prices.length; i++) {
            if(prices[i] <= curr_price) {
                curr_price = prices[i];
            } else {
                max_profit = Math.max(max_profit, prices[i] - curr_price);
            }
        }

        return max_profit;
    }
}
