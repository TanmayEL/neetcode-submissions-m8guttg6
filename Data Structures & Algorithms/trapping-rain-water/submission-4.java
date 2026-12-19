class Solution {
    public int trap(int[] height) {
        int[] maxLeft = new int[height.length];
        int[] maxRight = new int[height.length];

        int maxVal = 0;

        for (int i = 0; i < height.length; i++) {
            maxLeft[i] = maxVal;
            maxVal = Math.max(maxVal, height[i]);
        }

        maxVal = 0;
        for (int i = height.length - 1; i >= 0; i--) {
            maxRight[i] = maxVal;
            maxVal = Math.max(maxVal, height[i]);
        }

        int ans = 0;
        for (int i = 0; i < height.length; i++) {
            int calc = Math.min(maxLeft[i], maxRight[i]) - height[i];

            if (calc > 0) {
                ans += calc;
            }
        }

        return ans;
    }
}
