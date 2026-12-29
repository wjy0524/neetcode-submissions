class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();

        int[] lastIdx = new int[26];

        for(int i=0; i<s.length(); i++){
            lastIdx[s.charAt(i)-'a'] = i;
        }

        int start = 0;
        int end = 0;

        for(int i=0; i<s.length(); i++){
            end = Math.max(end, lastIdx[s.charAt(i)-'a']);
            if(end==i){
                ans.add(end-start+1);
                start = end + 1;
            }
        }

        return ans;
    }
}
