class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length-k+1];
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for(int right=0; right<nums.length; right++){
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            if(right>=k){
                int out = nums[right - k];
                map.put(out, map.get(out) - 1);
                if (map.get(out) == 0) map.remove(out);
            }
            if (right >= k - 1) {
                ans[right - k + 1] = map.lastKey();
            }
        }

        return ans;
    }
}
