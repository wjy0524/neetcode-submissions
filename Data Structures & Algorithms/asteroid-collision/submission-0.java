class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;

        List<Integer> ans = new ArrayList<>();
    
        Deque<Integer> aster = new ArrayDeque<>();

        for(int i=0; i<n; i++){
            if(asteroids[i] > 0){
                aster.push(asteroids[i]);
            }else{
                //this one going left
                boolean movingLeftDestroyed = false;
                int movingLeftAsterSize = - asteroids[i];
                while(!aster.isEmpty()){
                    int movingRightAsterSize = aster.pop();
                    if(movingRightAsterSize > movingLeftAsterSize){
                        aster.push(movingRightAsterSize);
                        movingLeftDestroyed = true;
                        break;
                    }else if (movingRightAsterSize == movingLeftAsterSize) { // 둘 다 파괴
                        movingLeftDestroyed = true;
                        break;
                    }
                }
                if(!movingLeftDestroyed) ans.add(-movingLeftAsterSize);
            }
        }
        while (!aster.isEmpty()) {
            ans.add(aster.pollLast());
        }

        // List<Integer> → int[]
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        return result;
    }
}