class Solution {
    public int trap(int[] height) {
        int totalArea = 0;
        int n = height.length;
        //prefix: 자기 자신을 제외한 왼쪽에 있는 height중에 가장 큰것
        //suffix: 자기 자신을 제외한 오른쪽에 있는 height중에 가장 큰것
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        prefix[0] = 0;
        suffix[n-1] = 0;

        //fill up the prefix
        for(int i=1; i<n; i++){
            prefix[i] = Math.max(prefix[i-1], height[i-1]);
        }

        //fill up the suffix
        for(int i=n-2; i>=0; i--){
            suffix[i] = Math.max(suffix[i+1], height[i+1]);
        }

        for(int i=0; i<n; i++){
            int water = Math.min(prefix[i], suffix[i]) - height[i];
            if(water > 0) totalArea += water;
        }

        return totalArea;

    }
}
