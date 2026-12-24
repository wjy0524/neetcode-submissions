class Solution {
    public boolean isAnagram(String s, String t) {  
        //note: Arrays.sort() takes O(nlogn)
        //the time complexity of this is O(nlogn)
        //the space complexity of this is O(n)

        //the length of s is not the same with the length of this -> it can't be anagram
        if(s.length() != t.length()) return false;

        char[] sortedS = s.toCharArray();
        char[] sortedT = t.toCharArray();

        Arrays.sort(sortedS);
        Arrays.sort(sortedT);

        return Arrays.equals(sortedS, sortedT);
    
    }
}
