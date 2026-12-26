class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        ROWS, COLS = len(matrix), len(matrix[0])
        
        top = 0
        bottom = ROWS - 1
        row = 0
        while top <= bottom:
            row = top + (bottom - top) // 2
            if target > matrix[row][-1]:
                top = row + 1
            elif target < matrix[row][0]:
                bottom = row - 1
            else:
                break
        
        if top > bottom:
            return False

        L = 0
        R = COLS - 1
        while L <= R:
            mid = L + (R - L) // 2
            if target < matrix[row][mid]:
                R = mid - 1
            elif target > matrix[row][mid]:
                L = mid + 1
            else:
                return True
        # mid = L + (R - L) // 2
        # print(mid)
        return False