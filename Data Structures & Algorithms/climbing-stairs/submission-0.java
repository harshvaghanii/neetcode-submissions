class Solution {
    public int climbStairs(int n) {
        if (n < 4)
            return n;
        int[] dp = new int[n + 1];
        for (int i = 0; i < dp.length; i++) {
            if (i < 4) {
                dp[i] = i;
                continue;
            }
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}