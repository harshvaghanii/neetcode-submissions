class Solution {
    public int rob(int[] nums) {

        if (nums.length == 1)
            return nums[0];
        if (nums.length == 2)
            return Math.max(nums[0], nums[1]);
        if (nums.length == 3)
            return Math.max(nums[0], Math.max(nums[1], nums[2]));

        int profit1 = helper(nums, 0, nums.length - 2);
        int profit2 = helper(nums, 1, nums.length - 1);

        return Math.max(profit1, profit2);
    }

    public int helper(int[] nums, int low, int high) {
        int n = nums.length;
        int[] dp = new int[n];

        dp[low] = nums[low];
        dp[low + 1] = Math.max(nums[low], nums[low + 1]);

        for (int i = low + 2; i <= high; i++) {
            dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
        }

        return dp[high];

    }

}