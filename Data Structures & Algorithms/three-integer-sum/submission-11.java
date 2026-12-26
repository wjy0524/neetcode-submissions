class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        //sort the nums in ascending order first
        Arrays.sort(nums);

        //iterate through sorted nums
        for(int i=0; i<n-2; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            //first number is fixed as i
            //with fixed first number, we need two pointers
            int left = i+1;
            int right = n-1;

            while(left < right){
                int fNum = nums[i];
                int sNum = nums[left];
                int tNum = nums[right];

                int sum = fNum + sNum + tNum;
                if(sum == 0){
                    ans.add(Arrays.asList(fNum, sNum, tNum));
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1]) left++;
                }else if(sum < 0){
                    left++;
                }else{
                    right--;
                }

            }
        }

        return ans;
    }
}
