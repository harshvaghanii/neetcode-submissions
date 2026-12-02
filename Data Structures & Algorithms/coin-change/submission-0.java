class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];

        for (int i = 0; i < dp[0].length; i++) {
            dp[0][i] = -1;
        }

        for (int i = 1; i < dp.length; i++) {
            for (int j = 1; j < dp[0].length; j++) {
                int included = -1;
                if (coins[i - 1] <= j) {
                    included = dp[i][j - coins[i - 1]];
                    if (included != -1)
                        included += 1;
                }
                int excluded = -1;
                excluded = dp[i - 1][j];
                if (included == -1 && excluded == -1)
                    dp[i][j] = -1;
                else if (included == -1)
                    dp[i][j] = excluded;
                else if (excluded == -1)
                    dp[i][j] = included;
                else
                    dp[i][j] = Math.min(included, excluded);
            }
        }
        return dp[dp.length - 1][dp[0].length - 1];
    }
}