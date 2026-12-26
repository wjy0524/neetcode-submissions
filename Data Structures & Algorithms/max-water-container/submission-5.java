class Solution {
    public int maxArea(int[] heights) {
        //time complexity is O(n)
        //space complexity is O(1)
        int left = 0;
        int right = heights.length -1 ;

        int mxArea = 0;

        while(left < right){
            int width = right - left;
            int height = Math.min(heights[left], heights[right]);
            int area = width * height;

            mxArea = Math.max(mxArea, area);

            //여기서 왼쪽을 옮길건가 오른쪽을 옮긴건가 정해야해
            //the way: 더 낮은 바를 옮기자
            if(heights[left] < heights[right]){
                left++;
            }else{
                right--;
            }
        }

        return mxArea;
    }
}
