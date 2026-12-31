class Solution {
    public int countSubstrings(String s) {
        int numOfPalindromes = 0;

        int n = s.length();

        boolean[][] dp = new boolean[n][n];

        for(int len = 1; len<=n; len++){
            for(int i=0; i<=n-len; i++){
                int j = i + len - 1;
                if(len==1 || len==2 && s.charAt(i) == s.charAt(j)){
                    dp[i][j] = true;
                }else{
                    dp[i][j] = dp[i+1][j-1] && s.charAt(i) == s.charAt(j);
                }
                if(dp[i][j]) numOfPalindromes++;
            }
        }

        return numOfPalindromes;
    }
}
