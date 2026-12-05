class Solution {
    public int trap(int[] height) {
        int trappedWater = 0;

        int left = 0, right = height[height.length - 1];

        int[] leftMax = new int[height.length];
        leftMax[0] = height[0];
        for(int i = 1; i < leftMax.length; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        int[] rightMax = new int[height.length];
        rightMax[rightMax.length - 1] = height[height.length - 1];
        for(int i = rightMax.length - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }


        for(int i = 0; i < height.length; i++) {
            trappedWater += Math.max(0, Math.min(leftMax[i], rightMax[i]) - height[i]);
        }
        // Math.min(leftMax, rightMax) - height[i];
        return trappedWater;        
    }
}


/**
0 1 2  3  4. 5. 6. 7. 8. 9. 10
[0, 2, 0, 3, 1, 0, 1, 3, 2, 1]

(j - i - 1) * Math.min(heights[i], heights[j])
1*2 => 2
i=4, j = 8
(j - i - 1) * Math.min(heights[i], heights[j])
3 * 

*/
