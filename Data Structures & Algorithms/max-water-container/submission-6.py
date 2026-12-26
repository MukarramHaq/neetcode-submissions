class Solution:
    def maxArea(self, heights: List[int]) -> int:
        # method for area of a rectangle
        maxArea = 0
        l, r = 0, len(heights) - 1
        while l < r:
            area = min(heights[l], heights[r]) * (r - l)
            print(area)
            if area > maxArea:
                maxArea = area
                print(maxArea)
            if heights[l] > heights[r]:
                r -= 1
            else:
                l += 1
        return maxArea