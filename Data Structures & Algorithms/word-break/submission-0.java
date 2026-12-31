class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        //dp[i] = s의 처음 i글자(s.substring(0, i))를 사전 단어들로 나눌 수 있는가? 
        int n = s.length();
        boolean[] dp = new boolean[n+1];

        //빈문자열은 나눌 수 가 없다
        dp[0] = true;
        for(int i=1; i<=n; i++){
            for(int j=0; j<=i-1; j++){
                if(dp[j] && wordDict.contains(s.substring(j, i))){
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];

    }
}
