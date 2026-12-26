class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        sCount = {}
        L = 0
        maxFreq = 0
        res = 0
        for R in range(len(s)):
            sCount[s[R]] = 1 + sCount.get(s[R], 0)
            maxFreq = max(sCount[s[R]], maxFreq)
            while (R - L + 1) - maxFreq > k:
                sCount[s[L]] -= 1
                L += 1
        res = max(res, R - L + 1)
        return res