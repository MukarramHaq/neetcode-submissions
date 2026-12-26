class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        # Maybe have a res variable
        # check two elements for every element that I check
        # of having a left and right pointer using two pointer technique
        # Maybe have a for loop and then a while loop inside it
        nums.sort()
        res = []
        for i, a in enumerate(nums):
            if a > 0:
                break
            
            if i > 0 and a == nums[i - 1]:
                continue

            l, r = i + 1, len(nums) - 1

            while l < r:
                threeSum = a + nums[l] + nums[r]
                if threeSum > 0:
                    r -= 1
                elif threeSum < 0:
                    l += 1
                else:
                    res.append([a, nums[l], nums[r]])
                    l += 1
                    r -= 1
                    while l < r and nums[l] == nums[l - 1]:
                        l += 1
        return res