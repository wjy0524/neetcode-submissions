class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        //dp[i][j] = dp[i+1][j-1] 안쪽 구간이 palindrome이고 s[i]==s[j]이면 dp[i][j]도 팔린드롬
        boolean[][] dp = new boolean[n][n];
        
        int start = 0;
        int maxLen = 1;

        for(int len=1; len<=n; len++){
            for(int i=0; i<=n-len; i++){
                int j = i + len - 1;
                //길이가 1인놈들은 무조건 팔린드롬
                if(len==1 || len==2 && s.charAt(i) == s.charAt(j)){
                    dp[i][j] = true;
                }else{
                    dp[i][j] = dp[i+1][j-1] && s.charAt(i) == s.charAt(j);
                }

                if(dp[i][j] && len > maxLen){
                    maxLen = len;
                    start = i;
                }
            }
        }

        return s.substring(start, start + maxLen);
    }
}
