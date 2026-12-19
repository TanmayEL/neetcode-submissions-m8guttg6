class Solution {
    public boolean isPresent(Map<Character, Integer> baseFreq, Map<Character, Integer> windowFreq) {
        try {
            for (Map.Entry<Character, Integer> entry : baseFreq.entrySet()) {
                if (baseFreq.get(entry.getKey()) > windowFreq.get(entry.getKey())) {
                    return false;
                    }
                } 
            } catch (NullPointerException e) {
                return false;
            }
        return true;
        }

    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        int l = 0;
        int r = 0;
        int min = 100001;
        String ans = "";
        Map<Character, Integer> baseFreq = new HashMap<>();

        for (char c : t.toCharArray()) {
            baseFreq.put(c, baseFreq.get(c) != null ? baseFreq.get(c) + 1 : 1);
        }

        Map<Character, Integer> windowFreq = new HashMap<>();

        for (r = 0; r < t.length(); r++) {
            windowFreq.put(s.charAt(r), windowFreq.get(s.charAt(r)) != null ? windowFreq.get(s.charAt(r)) + 1 : 1);
        }

        if (isPresent(baseFreq, windowFreq)) return s.substring(l, r);

        while (r < s.length()) {
            char currChar = s.charAt(r);
            windowFreq.put(currChar, windowFreq.get(currChar) != null ? windowFreq.get(currChar) + 1 : 1);

            while (isPresent(baseFreq, windowFreq)) {
                min = Math.min(min, (r - l + 1));
                ans = (r - l + 1) <= min ? s.substring(l, r + 1) : ans;
                windowFreq.put(s.charAt(l), windowFreq.get(s.charAt(l)) - 1);
                l++;
            }
            r++;
        }

        return ans;
        
    }
}
