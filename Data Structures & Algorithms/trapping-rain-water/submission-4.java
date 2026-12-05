class Solution {
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = height[left], rightMax = height[right], res = 0;
        
        while(left < right) {
            if(leftMax < rightMax) {
                left += 1;
                res += Math.max(0, leftMax - height[left]);
                leftMax = Math.max(leftMax, height[left]);
            } else {
                right -= 1;
                res += Math.max(0, rightMax - height[right]);
                rightMax = Math.max(rightMax, height[right]);
            }
        }
        
        
        return res;
    }
}
