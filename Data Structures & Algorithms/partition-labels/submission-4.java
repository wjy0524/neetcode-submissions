class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();

        //if the freq of alpha is 1, then it can be splited as itself
        //if not, we need to know the start and the end
        int[] lastIdx = new int[26];

        for(int i=0; i<s.length(); i++){
            lastIdx[s.charAt(i)-'a'] = i;
        }

        int start = 0;
        int end = 0;
        for(int i=0; i<s.length(); i++){
            end = Math.max(end, lastIdx[s.charAt(i) - 'a']);   // 항상 먼저 확장
            if (i == end) {                                     // 현재 칸이 파티션의 끝
                ans.add(end - start + 1);
                start = i + 1;
            }
        }

        return ans;

    }
}
