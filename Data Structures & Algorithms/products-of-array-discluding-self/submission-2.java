class Solution {
    public int[] productExceptSelf(int[] nums) {
        int currentProd = nums[0];
        int[] prePostFix = new int[nums.length];

        for (int i = 0; i < nums.length; i ++) {
            if (i == 0) {
                prePostFix[i] = 1;
                continue;
            }
            prePostFix[i] = currentProd;
            currentProd *= nums[i];
        }

        currentProd = nums[nums.length - 1];

        for (int i = nums.length - 1; i >= 0; i--) {
            if (i == nums.length - 1) {
                continue;
            }
            prePostFix[i] *= currentProd;
            currentProd *= nums[i];

        }
        return prePostFix;
    }
}  
