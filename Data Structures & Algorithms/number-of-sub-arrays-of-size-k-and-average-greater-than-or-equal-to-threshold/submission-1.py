class Solution:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        summ = 0
        avg = 0
        res = 0
        L = 0
        for R in range(k):
            summ += arr[R] 
        
        avg = summ / k
        if avg >= threshold:
            res += 1
        
        for R in range(k, len(arr)):
            summ -= arr[L]
            summ += arr[R]
            avg = summ / k
            if avg >= threshold:
                res += 1
            L += 1

        return res
                