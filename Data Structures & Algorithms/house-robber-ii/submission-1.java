class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        return Math.max(robRange(nums, 0, nums.length-1), robRange(nums, 1, nums.length));
    }

    private int robRange(int[] nums, int start, int end) {
        int len = end - start;
        if(len == 1) return nums[start];
        //define dp[i] first
        //dp[i] = 0번부터 i번 집까지만 봤을 때 훔칠 수 있는 최대 금액
        int[] dp = new int[nums.length];
        dp[0] = nums[start];
        dp[1] = Math.max(nums[start], nums[start+1]);
        //점화식
        //그 집을 털경우: dp[i] = nums[i] + dp[i-2]
        //그 집을 안 털경우: dp[i] = dp[i-1
        for(int i=2; i<len; i++){
            dp[i] = Math.max(nums[start+i] + dp[i-2], dp[i-1]);
        }

        return dp[len-1];
    }
}
