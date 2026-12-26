class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Validating rows
        for(int i = 0; i < 9; i++){
            Set<Character> set = new HashSet<>();
            for(int j = 0; j < 9; j++){
                char c = board[i][j];
                if(set.contains(c)){
                    return false;
                }else if(c != '.'){
                    set.add(c);
                }
            }
        }

        // Validating Columns
        for(int i = 0; i < 9; i++){
            Set<Character> set = new HashSet<>();
            for(int j = 0; j < 9; j++){
                char c = board[j][i];
                if(set.contains(c)){
                    return false;
                }else if(c != '.'){
                    set.add(c);
                }
            }
        }

        // Validating each sub grids
        int[][] starts = {
            {0,0}, {0,3}, {0,6},
            {3,0}, {3,3}, {3,6},
            {6,0}, {6,3}, {6,6}
        };
        // start is {0,0}
        for(int[] start: starts){
            Set<Character> set = new HashSet<>();
            for(int row = start[0]; row < start[0] + 3; row++){
                for(int cols = start[1]; cols < start[1] + 3; cols++){
                    char c = board[row][cols];
                    if(set.contains(c)){
                        return false;
                    }else if(c != '.'){
                        set.add(c);
                    }
                }
            }
        }

        return true;
    }
}
