class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();

        for(String str : strs){
            char[] arry = str.toCharArray();
            Arrays.sort(arry);
            String sortedKey = new String(arry);
            if(anagrams.containsKey(sortedKey)){
                anagrams.get(sortedKey).add(str);
            }else{
                anagrams.put(sortedKey, new ArrayList<>());
                anagrams.get(sortedKey).add(str);
            }
        }
        
        return new ArrayList<>(anagrams.values());
    }
}
