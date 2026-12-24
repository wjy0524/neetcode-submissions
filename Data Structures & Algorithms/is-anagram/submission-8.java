class Solution {
    public boolean isAnagram(String s, String t) {  
        //the time complexity of this is O(n)
        //the space complexity of this is O(n)

        //the length of s is not the same with the length of this -> it can't be anagram
        if(s.length() != t.length()) return false;

        char[] arrayS = s.toCharArray();
        char[] arrayT = t.toCharArray();

        Arrays.sort(arrayS);
        Arrays.sort(arrayT);

        String sortedS = new String(arrayS);
        String sortedT = new String(arrayT);

        if(sortedS.equals(sortedT)){
            return true;
        }

        return false;
    
    }
}
