class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rowSets = new HashSet[9];
        Set<Character>[] colSets = new HashSet[9];
        Set<Character>[] boxSets = new HashSet[9];

        for(int i=0; i<9; i++){
            rowSets[i] = new HashSet<>();
            colSets[i] = new HashSet<>();
            boxSets[i] = new HashSet<>();
        }

        for(int r=0; r<9; r++){
            for(int c=0; c<9; c++){
                char num = board[r][c];
                if(num == '.') continue;
                if(!rowSets[r].add(num)) return false;
                if(!colSets[c].add(num)) return false;

                //box index
                int boxIdx = r / 3 * 3 + c / 3;
                if(!boxSets[boxIdx].add(num)) return false;
            }
        }

        return true;
        
    }
}
