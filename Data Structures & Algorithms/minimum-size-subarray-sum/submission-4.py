class Solution:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        L = 0
        res = float('inf')
        sum = 0
        R = 0

        while R < len(nums):
        #for R in range(len(nums) - 1):
            sum += nums[R]
            windowSize = (R - L) + 1
            if sum >= target:
                #print('yup')
                res = min(res, windowSize)
                L += 1
                R = L
                sum = 0
            else:
                R += 1
            #print(R)

        
        if res == float('inf'):
            return 0
        
        return res