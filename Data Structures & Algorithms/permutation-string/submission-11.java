class Solution {
    public boolean checkInclusion(String s1, String s2) {
        //if s1 is longer than s2 it's false
        if(s1.length() > s2.length()) return false;

        int[] s1Freq = new int[26];

        //window size is fixed as s1 length
        int[] windowFreq = new int[26];

        for(int i=0; i<s1.length(); i++){
            s1Freq[s1.charAt(i) - 'a']++;
        }

        int windowSize = s1.length();
        //try the first window
        for(int i=0; i<windowSize; i++){
            windowFreq[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(s1Freq, windowFreq)){
            return true;
        }

        int left = 0;

        for(int right=windowSize; right<s2.length(); right++){
            windowFreq[s2.charAt(left) - 'a']--;
            windowFreq[s2.charAt(right) - 'a']++;
            if(Arrays.equals(s1Freq, windowFreq)){
                return true;
            }
            left++;
        }
        return false;
    }
}
