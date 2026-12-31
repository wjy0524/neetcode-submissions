class Solution {
    public int coinChange(int[] coins, int amount) {
        //dp[i] = i dollars를 만들기 위해 필요한 필요한 최소 코인의 수 

        int[] dp = new int[amount+1];
        Arrays.fill(dp, amount+1);
        dp[0] = 0;

        for(int i=1; i<=amount; i++){
            for(int c : coins){
                if(i - c >= 0){  //only when i-c isn't negative
                    dp[i] = Math.min(dp[i], dp[i-c] + 1);
                }
            }
        }

        return dp[amount] == amount+1 ? -1 : dp[amount];
    }
}
