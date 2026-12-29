class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> ans = new ArrayList<>();

        for(int[] interval : intervals){
            //가장 처음 ans가 비었으면 
            if(ans.isEmpty()){
                ans.add(interval);
            }else{
                int[] prevInter = ans.getLast();
                int prevStart = prevInter[0];
                int prevEnd = prevInter[1];

                int curStart = interval[0];
                int curEnd = interval[1];
                //compare the start
                //if they are the same, they are overlapped for sure 
                if(prevStart == curStart || curStart <= prevEnd){
                    int combinedEnd = Math.max(curEnd, prevEnd);
                    ans.set(ans.size()-1, new int[]{prevStart, combinedEnd});
                }else{ //not overlapped
                    ans.add(new int[]{curStart, curEnd});
                }

            }
        }

        return ans.toArray(new int[0][]);
    }
}
