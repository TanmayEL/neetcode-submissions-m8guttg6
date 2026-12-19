class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int r = 0;
        int maxLen = 0;

        int maxUnique = 0;
        Map<Character, Integer> countMap = new HashMap<>();

        while (r < s.length()) {
            char currChar = s.charAt(r);
            countMap.put(currChar, countMap.containsKey(currChar) ? countMap.get(currChar) + 1 : 1);
            maxUnique = Math.max(maxUnique, countMap.get(currChar));

            while (l < r && ((r - l + 1) - maxUnique) > k) {
                countMap.put(s.charAt(l), countMap.get(s.charAt(l)) - 1);
                l++;
            }

            maxLen = Math.max(maxLen, (r - l + 1));
            r++;
        }

        return maxLen;
    }
}
