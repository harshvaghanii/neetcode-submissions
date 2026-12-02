class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i < dp.length; i++) {
            for (int j = 0; j < n; j++) {
                int coin = coins[j];
                if (i - coin >= 0) {
                    if (dp[i - coin] == -1)
                        continue;
                    dp[i] = Math.min(1 + dp[i - coin], dp[i]);
                }
            }
            if (dp[i] == Integer.MAX_VALUE)
                dp[i] = -1;
        }

        return dp[dp.length - 1];
    }
}