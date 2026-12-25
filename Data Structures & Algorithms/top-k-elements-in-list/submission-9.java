class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;

        Map<Integer, Integer> freq = new HashMap<>();

        for(int num : nums){
            freq.put(num, freq.getOrDefault(num, 0)+1);
        }

        int[] answer = new int[k];
        int cnt = 0;

        List<Integer>[] freqArry = new List[n+1];

        for(int i=1; i<=n; i++){
            freqArry[i] = new ArrayList<>();
        }

        for(int key : freq.keySet()){
            freqArry[freq.get(key)].add(key);
        }

        for(int i=n; i>=1 && cnt < k; i--){
            for(int num : freqArry[i]){
                answer[cnt] = num;
                cnt++;
            }
        }

        return answer;
    }
}
