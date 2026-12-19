class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int ans = 0;
        int curr = 0;

        for (int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];
            if (!numSet.contains(currentNum - 1)) {
                curr = 1;
                while (numSet.contains(currentNum + 1)) {
                    currentNum += 1;
                    curr += 1;
                }
            }
            ans = Math.max(curr, ans);
        }

        return ans;

    }
}
