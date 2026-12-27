class Solution {
    public int characterReplacement(String s, int k) {
        int longest = 0;
        int left = 0;
        int[] cnt = new int[26];

        for(int right=0; right<s.length(); right++){
            cnt[s.charAt(right)-'A']++;
            
            int mxFreq = 0;
            for(int freq : cnt){
                mxFreq = Math.max(mxFreq, freq);
            }

            while ((right - left + 1) - mxFreq > k) {
                cnt[s.charAt(left) - 'A']--;
                left++;
                for(int freq : cnt){
                    mxFreq = Math.max(mxFreq, freq);
                }  // 뺀 문자가 최빈 문자였을 수도 있으니 다시 계산
            }

            longest = Math.max(longest, right-left+1);
        }

        return longest;

    }
}
