class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        for i in range(len(matrix)):
            row = matrix[i]
            #print(row)
            if target > row[len(row) - 1]:
                #print("Continued")
                continue
            else:
                left = 0
                right = len(row) - 1
                while left <= right:
                    mid = left + (right - left) // 2
                    #print("runned")
                    if target > row[mid]:
                        left = mid + 1
                    elif target < row[mid]:
                        right = mid - 1
                    else:
                        return True
        return False