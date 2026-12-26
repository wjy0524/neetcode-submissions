class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int idx1 = 0;
        int idx2 = numbers.length - 1;

        while(idx1 < idx2){
            int fNum = numbers[idx1];
            int sNum = numbers[idx2];
            int sum = fNum + sNum;

            if(sum == target){
                return new int[]{idx1 + 1, idx2 + 1};
            }else if(sum < target){
                idx1++;
            }else{ //if sum > target
                idx2--;
            }
        }

        return new int[]{};
    
    }
}
