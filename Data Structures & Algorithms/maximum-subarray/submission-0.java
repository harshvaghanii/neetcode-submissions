class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int curr_sum = 0;

        for (int num : nums) {
            curr_sum += num;
            maxSum = Math.max(maxSum, curr_sum);
            curr_sum = curr_sum < 0 ? 0 : curr_sum;
        }
        return maxSum;
    }
}