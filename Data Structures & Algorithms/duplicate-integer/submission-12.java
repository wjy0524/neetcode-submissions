class Solution {
    public boolean hasDuplicate(int[] nums) {
        //time complexity is O(n)
        //space complexity is O(n)

        //set that contains the nums
        Set<Integer> seen = new HashSet<>();

        for(int n : nums){
            if(!seen.add(n)) return true;
        }

        return false;
    }
}