class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        //hashmap: key: num, val: freq
        Map<Integer, Integer> freq = new HashMap<>();

        for(int num : nums){
            freq.put(num, freq.getOrDefault(num, 0)+1);
        }

        //frequency of each number could vary between 0 and n
        List<Integer>[] freqArry = new List[n+1];
        //iterate through map to fill up freqArry

        for(int i=1; i<=n; i++){
            freqArry[i] = new ArrayList<>();
        }

        for(int key : freq.keySet()){
            freqArry[freq.get(key)].add(key);
        }

        int cnt = 0;
        int[] ans = new int[k];

        for(int i=n; i>=1 && cnt < k; i--){
            for(int num : freqArry[i]){
                if(cnt < k){
                    ans[cnt] = num;
                    cnt++;
                }
            }
        }

        return ans;
    }
}
