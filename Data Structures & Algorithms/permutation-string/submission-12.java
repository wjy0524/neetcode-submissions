class Solution {
    public boolean checkInclusion(String s1, String s2) {
        //time complexity is O(n)
        //space complextiy is O(n)
        if(s1.length() > s2.length()) return false;

        int[] s1Freq = new int[26];
        int[] s2Window = new int[26];

        for(int i=0; i<s1.length(); i++){
            s1Freq[s1.charAt(i) - 'a']++;
        }

        int windowSize = s1.length();

        for(int i=0; i<windowSize; i++){
            s2Window[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(s1Freq, s2Window))return true;

        int left = 0;
        for(int right=windowSize; right<s2.length(); right++){
            s2Window[s2.charAt(left) - 'a']--;
            s2Window[s2.charAt(right) - 'a']++;
            if(Arrays.equals(s1Freq, s2Window))return true;
            left++;
        }

        return false;
    }
}
