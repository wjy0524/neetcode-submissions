class Solution {
    public int characterReplacement(String s, int k) {
        int longest = 0;
        int left = 0;

        int[] windowFreq = new int[26];

        for(int right=0; right<s.length(); right++){
            windowFreq[s.charAt(right)-'A']++;

            int mxFreq = 0;

            for(int freq : windowFreq){
                mxFreq = Math.max(mxFreq, freq);
            }

            //window안에 most freq가 아닌 alpha이 k개의 개수 보다 많으면
            //그렇게 못ㅎ마
            while(((right-left+1) - mxFreq) > k){
                mxFreq = 0;
                //그럼 가장 왼쪽에 있는걸 window에서 빼고 다시 mxFreq 세야함
                windowFreq[s.charAt(left)-'A']--;
                left++;
                //window안에서 most freq 수 다시세기
                for(int freq : windowFreq){
                    mxFreq = Math.max(mxFreq, freq);
                }
            }

            //longest update
            longest = Math.max(longest, right-left+1);
        }

        return longest;


    }
}
