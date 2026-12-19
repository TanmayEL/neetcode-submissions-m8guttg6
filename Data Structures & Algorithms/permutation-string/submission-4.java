class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if (s2.length() < s1.length()) {
            return false;
        }
        
        int[] s1Arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            s1Arr[s1.charAt(i) - 'a']++;
        }

        int[] s2Arr = new int[26];
        int l = 0;
        int r = 0;

        while (r < s1.length()) {
            s2Arr[s2.charAt(r) - 'a']++;
            r++;
        }

        if (Arrays.equals(s1Arr, s2Arr)) {
                return true;
            }

        while (r < s2.length()) {
            s2Arr[s2.charAt(l) - 'a']--;
            s2Arr[s2.charAt(r) - 'a']++;
            l++;
            r++;

            if (Arrays.equals(s1Arr, s2Arr)) {
                return true;
            }
        }

        return false;


    }
}
