class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Validate Rows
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

        //Validate Columns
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

        // Validate 3x3 grid
        int [][] starts = {
            {0,0}, {0,3}, {0,6},
            {3,0}, {3,3}, {3,6},
            {6,0}, {6,3}, {6,6}
        };

        for(int [] start: starts){
            Set<Character> set = new HashSet<>();
            for(int row = start[0]; row < start[0] + 3; row++){
                for(int col = start[1]; col < start[1] + 3; col++){
                    char c = board[row][col];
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
