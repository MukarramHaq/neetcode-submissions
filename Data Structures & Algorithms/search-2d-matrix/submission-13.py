class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        ROWS, COLS = len(matrix), len(matrix[0])
        
        top, bottom = 0, ROWS - 1

        print(top, bottom)

        while top <= bottom:
            middleRow = (top + bottom) // 2
            print(middleRow)
            if target > matrix[middleRow][-1]:
                top = middleRow + 1
            elif target < matrix[middleRow][0]:
                bottom = middleRow - 1
            else:
                break

        if top > bottom:
            return False
        middleRow = (top + bottom) // 2
        l, r = 0, COLS - 1
        while l <= r:
            mid = (l + r) // 2
            if target > matrix[middleRow][mid]:
                l = mid + 1
            elif target < matrix[middleRow][mid]:
                r = mid - 1
            else:
                return True

        return False