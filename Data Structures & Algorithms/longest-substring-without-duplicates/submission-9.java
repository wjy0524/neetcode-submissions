class Solution {
    public int lengthOfLongestSubstring(String s) {
        //time complexity is O(n)
        //space complexity is O(n)
        int left = 0;
        int longest = 0;

        Set<Character> alpha = new HashSet<>();

        for(int right=0; right<s.length(); right++){
            while(alpha.contains(s.charAt(right))){
                alpha.remove(s.charAt(left));
                left++;
            }
            alpha.add(s.charAt(right));
            longest = Math.max(longest, right-left+1);
        }

        return longest;
    }
}
