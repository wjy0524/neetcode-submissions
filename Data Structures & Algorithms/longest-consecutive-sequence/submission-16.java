class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> numSet = new HashSet<>();

        for(int num : nums){
            numSet.add(num);
        }

        int longest = 0;

        for(int num : numSet){
            //시작점인지 확인 num-1이 없으면 시작점임
            if(!numSet.contains(num-1)){
                int curSeq = 1;
                while(numSet.contains(num+1)){
                    num++;
                    curSeq++;
                }
                //update longetst
                longest = Math.max(longest, curSeq);
            }
        }

        return longest;
    }
}
