class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> numSet = new HashSet<>();

        int longest = 0;

        for(int num : nums){
            numSet.add(num);
        }

        for(int num : numSet){
            int seq = 0;
            // 이 num이 시작점인지 보기
            if(!numSet.contains(num-1)){
                seq = 1;
                while(numSet.contains(num+1)){
                    num++;
                    seq++;
                }
                //compare it with longest
                longest = Math.max(longest, seq);
            }
        }

        return longest;
    }
}
