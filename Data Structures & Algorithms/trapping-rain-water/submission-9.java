class Solution {
    public int trap(int[] height) {
        //time complexity is O(n)
        //space complexity is O(n)
        int totalArea = 0;

        int n = height.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 0;
        suffix[n-1] = 0;

        for(int i=1; i<n; i++){
            prefix[i] = Math.max(prefix[i-1], height[i-1]);
        }

        for(int i=n-2; i>=0; i--){
            suffix[i] = Math.max(suffix[i+1], height[i+1]);
        }

        for(int i=0; i<n; i++){
            int water = Math.min(prefix[i], suffix[i]) - height[i];
            if(water>0) totalArea += water;
        }
        
        return totalArea;
    }
}
