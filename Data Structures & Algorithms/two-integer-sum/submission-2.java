class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {   
            int num = nums[i];

            Integer indexVal = map.get(target - num);

            if (indexVal != null) {
                return new int[]{indexVal, i};
            }

            map.put(num, i);

        }

        return new int[0];
    }
}
