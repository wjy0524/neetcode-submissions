class Solution {
    //n is the number of rows
    //m is the number of cols
    int n, m;
    public int numIslands(char[][] grid) {
        n = grid.length;
        m = grid[0].length;

        //dir Array
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, -1, 0, 1};

        boolean[][] visited = new boolean[n][m];

        Deque<int[]> q = new ArrayDeque<>();

        int numOfIslands = 0;
        
        for(int r=0; r<n; r++){
            for(int c=0; c<m; c++){
                //if grid is 1 and hasn't been visited
                //its where to start BFS
                if(grid[r][c] == '1' && !visited[r][c]){
                    q.offer(new int[]{r, c});
                    visited[r][c] = true;

                    //count that island
                    numOfIslands++;
                    
                    while(!q.isEmpty()){
                        int[] cur = q.poll();
                        int curRow = cur[0];
                        int curCol = cur[1];

                        for(int dir=0; dir<4; dir++){
                            int nxtRow = curRow + dr[dir];
                            int nxtCol = curCol + dc[dir];

                            if(isRange(nxtRow, nxtCol) && grid[nxtRow][nxtCol] == '1' && !visited[nxtRow][nxtCol]){
                                //mark it as visited
                                visited[nxtRow][nxtCol] = true;
                                q.offer(new int[]{nxtRow, nxtCol});
                            }
                        }

                    }
                }
            }
        }

        return numOfIslands;
    }

    private boolean isRange(int row, int col){
        return row>=0 && col>=0 && row<n && col<m;
    }
}
