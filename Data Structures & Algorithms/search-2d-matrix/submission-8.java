class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROWS = matrix.length, COLS = matrix[0].length;
        int top = 0, bot = ROWS - 1;

        while(top <= bot){
            int midRow = (top + bot) / 2;
            if(target > matrix[midRow][COLS - 1]){
                top = midRow + 1;
            }else if(target < matrix[midRow][0]){
                bot = midRow - 1;
            }else{ // Meaning the element lies within this row
                break;
            }
        }

        // Means non of the rows contain the target value.
        if(!(top <= bot)){
            return false;
        }

        int l = 0, r = COLS - 1;
        int row = (top + bot) / 2;
        while(l <= r){
            // int mid = (l + r) / 2;
            int mid = l + (r - l) / 2;
            if(target > matrix[row][mid]){
                l = mid + 1;
            }else if(target < matrix[row][mid]){
                r = mid - 1;
            }else{
                return true;
            }
        }

        return false;
    }
}
