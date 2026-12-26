class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        charMap = {}
        res = 0
        L = 0

        for R in range(len(s)):
            charMap[s[R]] = 1 + charMap.get(s[R], 0)

            while (R - L + 1) - max(charMap.values()) > k:
                charMap[s[L]] -= 1
                L += 1
            
            res = max(R - L + 1, res)
        return res