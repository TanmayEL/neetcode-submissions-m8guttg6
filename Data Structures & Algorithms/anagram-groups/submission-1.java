class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        /*
            Brute force:
            for words in strs:
                check with all others and then add it to list of list based on 1st word in that list

            Convert to frequency array, and then make it as a key for dictionary and then the words as value arrays
        */

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            List<String> words = map.getOrDefault(key, new ArrayList<>());
            words.add(str);

            map.put(key, words);
        }

        return new ArrayList(map.values());
    }
}
