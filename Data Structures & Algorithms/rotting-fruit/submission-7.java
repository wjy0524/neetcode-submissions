class Solution {
    //this is a flood fill problem
    int n, m;
    public int orangesRotting(int[][] grid) {
        n = grid.length;
        m = grid[0].length;

        //dir array 
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, -1, 0, 1};

        int[][] visited = new int[n][m];

        for(int[] row : visited){
            Arrays.fill(row, -1);
        }

        //all the rotten fruits are the starting points
        Deque<int[]> q = new ArrayDeque<>();

        for(int r=0; r<n; r++){
            for(int c=0; c<m; c++){
                //find all the rotten fruit 
                //put it into q and mark it as 0 in visited
                if(grid[r][c] == 2){
                    q.offer(new int[]{r, c});
                    visited[r][c] = 0;
                }
            }
        }

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int curRow = cur[0];
            int curCol = cur[1];

            for(int dir=0; dir<4; dir++){
                int nxtRow = curRow + dr[dir];
                int nxtCol = curCol + dc[dir];
                if(isRange(nxtRow, nxtCol) && visited[nxtRow][nxtCol] == -1 && grid[nxtRow][nxtCol] == 1){
                    //then now we can contaminate
                    visited[nxtRow][nxtCol] = visited[curRow][curCol] + 1;
                    q.offer(new int[]{nxtRow, nxtCol});
                }
            }
        }

        int time = 0;

        //now find the maximum min taken to be contaminated
        for(int r=0; r<n; r++){
            for(int c=0; c<m; c++){
                //if it a fresh oragne and its visited sill -1 it means it has never been contaminated
                if(grid[r][c] == 1 && visited[r][c] == -1) return -1;
                time = Math.max(time, visited[r][c]);
            }
        }

        return time;


    }

    private boolean isRange(int row, int col){
        return row>=0 && col>=0 && row<n && col<m;
    }
}
