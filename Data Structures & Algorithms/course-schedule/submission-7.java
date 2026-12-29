class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0; i<numCourses; i++){
            adjList.add(new ArrayList<>());
        }

        int[] numOfPrereq = new int[numCourses];

        for(int[] prereq : prerequisites){
            int preClass = prereq[1];
            int nxtClass = prereq[0];
            adjList.get(preClass).add(nxtClass);
            numOfPrereq[nxtClass]++;
        }

        boolean[] taken = new boolean[numCourses];

        Deque<Integer> q = new ArrayDeque<>();
        //put all the starting classes, which don't have prereq
        for(int i=0; i<numCourses; i++){
            if(numOfPrereq[i] == 0){
                q.offer(i);
                taken[i] = true;
            }
        }

        while(!q.isEmpty()){
            int curClass = q.poll();
            for(int nxtClass : adjList.get(curClass)){
                numOfPrereq[nxtClass]--;
                if(!taken[nxtClass]){
                    if(numOfPrereq[nxtClass] == 0){
                        q.offer(nxtClass);
                        taken[nxtClass] = true;
                    }
                }
            }
        }

        for(int i=0; i<numCourses; i++){
            if(!taken[i]){
                return false;
            }
        }

        return true;


    }
}
