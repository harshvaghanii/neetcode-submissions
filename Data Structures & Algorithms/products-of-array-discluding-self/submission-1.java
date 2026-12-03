class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        res[0] = 1;
        for(int i = 1; i < nums.length; i++) {
            res[i] = res[i-1] * nums[i - 1];
        }
        int prod = 1;
        for(int i = nums.length - 1; i >= 0; i--) {
            res[i] = res[i] * prod;
            prod *= nums[i];
        }
        return res;
    }

    private void print(int[] arr) {
        for(int num: arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}  

