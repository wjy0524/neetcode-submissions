class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length-k+1];

        //pq에 (num, idx) array로 놓고 num 큰걸 뽑자
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for(int i=0; i<nums.length; i++){
            pq.offer(new int[]{nums[i], i});
            
            if(i+1 >= k){
                //pq에서 top 뽑아서 정답기록
                //근데 pq에서 뽑은게 window안에 있는 거여야해
                //그 밖에 있는 놈은 pq에서 다 제거
                while(pq.peek()[1] < i-k+1){
                    pq.poll();
                }
                ans[i-k+1] = pq.peek()[0];
            }
        }

        return ans;
    }
}
