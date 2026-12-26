class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        # So we don't have to actually replace the characters
        sCount = {}
        res = 0
        L = 0
        maxF = 0
        for R in range(len(s)):
            c = s[R]
            sCount[c] = 1 + sCount.get(c, 0)
            maxF = max(sCount[c], maxF)
            
            while (R - L + 1) - maxF > k:
                sCount[s[L]] -= 1
                L += 1
            res = max(res, R - L + 1)
        
        return res
                
        
