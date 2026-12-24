class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();

        for(String str : strs){
            int[] cnt = new int[26];
            for(char c : str.toCharArray()) cnt[c - 'a']++;
            String sortedKey = Arrays.toString(cnt);
            
            anagrams.computeIfAbsent(sortedKey, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(anagrams.values());
    }
}
