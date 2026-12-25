class Solution {
    public int[] productExceptSelf(int[] nums) {
        //time complexity is O(n)
        //space complexity is O(n)
        //prefix and suffix로 푸는 문제
        int n = nums.length;
        //ans
        int[] ans = new int[n];

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 1;
        suffix[n-1] = 1;

        for(int i=1; i<n; i++){
            prefix[i] = prefix[i-1] * nums[i-1];
        }

        for(int i=n-2; i>=0; i--){
            suffix[i] = suffix[i+1] * nums[i+1];
        }

        for(int i=0; i<n; i++){
            ans[i] = prefix[i] * suffix[i];
        }

        return ans;

    }
}  
