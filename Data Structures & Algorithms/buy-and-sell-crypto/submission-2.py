class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        L, R = 0, 1
        maxP = 0

        while R < len(prices):
            if prices[L] < prices[R]:
                maxP = max(prices[R] - prices[L], maxP)
            else:
                L = R
            R += 1
        return maxP
            

