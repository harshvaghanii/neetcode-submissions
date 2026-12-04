class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;

        int left = 0, right = heights.length - 1;

        while(left < right) {
            maxArea = Math.max(maxArea, Math.min(heights[left], heights[right]) * (right - left));
            if(heights[left] <= heights[right]) {
                left += 1;
            } else {
                right -= 1;
            }
        }

        return maxArea;
    }
}
