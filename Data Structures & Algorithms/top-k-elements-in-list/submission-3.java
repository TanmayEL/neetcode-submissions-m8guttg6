class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
            map number -> count (O(n))

                1 : 1
                2 : 4
                3 : 2
        */

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        int[] output = new int[k];
        int outputLen = 0;

        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            Integer val = entry.getValue();
            buckets.get(val).add(key);
        }

        // System.out.println(buckets);
        for (int i = buckets.size() - 1; i >= 0; i--) {
            List<Integer> bucket = buckets.get(i);

            for (Integer num : bucket) {
                output[outputLen++] = num;

                if (outputLen == k) return output;
            }
        }

        return output;
    }
}
