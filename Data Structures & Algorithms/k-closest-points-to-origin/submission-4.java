class Solution {
    public int[][] kClosest(int[][] points, int k) {
        //we can put int[] as element in pq (where int[0]=row, int[1]=col, int[2]=dist) prioritized the smallest dist
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[2], a[2]));
        for(int[] point : points){
            pq.offer(new int[]{point[0], point[1], getDistFromOrigin(point[0], point[1])});
            if(pq.size() > k){
                pq.poll();
            }
        }
        int[][] ans = new int[k][2];

        for(int i=0; i<k; i++){
            int[] cur = pq.poll();
            ans[i][0] = cur[0];
            ans[i][1] = cur[1];
        }

        return ans;

    }

    private int getDistFromOrigin(int row, int col){
        return (int)(Math.pow(row, 2) + Math.pow(col, 2));
    }
}
