class Solution {
    public int lengthOfLIS(int[] nums) {
        int maxLen = 0;
        //dp[i] = nums[i]로 끝나는 증가 부분 수열 중 가장 긴 것의 길이
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        //dp[i-1]은 ith number이전의 가장 나중의 nums[i] 보다 작은 수
        for(int i=0; i<n; i++){
            int latestBiggest = 0;
            for(int j=0; j<i; j++){
                if(nums[j] < nums[i]){
                    if(latestBiggest < dp[j]){
                        latestBiggest = dp[j];
                        dp[i] = dp[j] + 1;
                    }
                }
            }
        }

        for(int i=0; i<n; i++){
            maxLen = Math.max(maxLen, dp[i]);
        }

        return maxLen;
    }
}
