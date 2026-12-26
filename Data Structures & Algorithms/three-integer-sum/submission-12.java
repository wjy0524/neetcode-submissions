class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;

        Arrays.sort(nums);

        for(int i=0; i<n-2; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            int fNum = nums[i];

            int left = i+1;
            int right = n-1;

            while(left < right){
                int sNum = nums[left];
                int tNum = nums[right];

                if(fNum + sNum + tNum == 0){
                    ans.add(Arrays.asList(fNum, sNum, tNum));
                    left++;
                    right--;
                    while(left<right && nums[left] == nums[left-1]) left++;
                }else if(fNum + sNum + tNum < 0){
                    left++;
                }else{
                    right--;
                }
            }
        }

        return ans;
    }
}
