class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;

        while (l < r) {
            int leftNum = numbers[l];
            int rightNum = numbers[r];

            if ((leftNum + rightNum) == target) {
                return new int[]{l + 1, r + 1};
            }

            else if ((leftNum + rightNum) < target) {
                l += 1;
            } else {
                r -= 1;
            }
        }

        return new int[0];
    }
}
