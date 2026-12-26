class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        # piles[i] = number of bananas in the ith pile
        # h = number of hours you have to eat all the bananas
        # k = bananas-per-hour rate
        # Choose a pile each hour and eat k bananas from that pile
        # if pile < k bananas you may finish eating the pile 
        # but you cannot eat from another pile in the same hour
        # return minimium k such that you can eat all bananas within h hours
        # in roder to use the binary search we have to sort the array
        l, r = 1, max(piles)
        while l < r:
            k = (l + r) // 2
            totalTime = 0
            for p in piles:
                totalTime += math.ceil(float(p) / k)
            if totalTime <= h:
                r = k
            else:
                l = k + 1
        return l
