class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;

        Set<Character> charSet = new HashSet<>();
        int maxLen = 0;

        while (r < s.length()) {
            while (!charSet.isEmpty() && charSet.contains(s.charAt(r)) && l < r) {
                charSet.remove(s.charAt(l));
                l++;
            }
            charSet.add(s.charAt(r));
            maxLen = Math.max(maxLen, (r - l + 1));
            r++;
        }

        return maxLen;
    }
}
