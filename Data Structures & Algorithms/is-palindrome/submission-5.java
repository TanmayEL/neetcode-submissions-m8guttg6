class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            while (l < s.length() && !Character.isLetterOrDigit(s.charAt(l))) {
                l += 1;
            }
            while (r > 0 && !Character.isLetterOrDigit(s.charAt(r))) {
                r -= 1;
            }
            if (l < s.length() && r > 0 && Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }

            l += 1;
            r -= 1;
        }

        return true;
    }
}
