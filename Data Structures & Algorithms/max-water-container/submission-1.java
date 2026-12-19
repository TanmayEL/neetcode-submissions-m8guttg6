class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int ans = 0;

        while (l < r) {
            ans = Math.max(Math.min(heights[l], heights[r]) * (r - l), ans);
            if (heights[r] > heights[l]) {
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }
}
