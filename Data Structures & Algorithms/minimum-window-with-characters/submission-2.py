class Solution:
    def minWindow(self, s: str, t: str) -> str:
        if t == '':
            return ''
        
        L = 0
        window, countT = {}, {}
        res, resLen = [-1, -1], float('inf')

        # Populate countT
        for c in t:
            countT[c] = 1 + countT.get(c, 0)
        
        have, need = 0, len(t)

        for R in range(len(s)):
            c = s[R]
            window[c] = 1 + window.get(c, 0)
            
            if c in countT and window[c] <= countT[c]:
                have += 1

            while have == need:
                if (R - L + 1) < resLen:
                    res = [L, R] # stores the indices of that smallest window
                    resLen = R - L + 1 # Length of the smallest valid window found so far
                
                window[s[L]] -= 1
                if s[L] in countT and window[s[L]] < countT[s[L]]:
                    have -= 1
                L += 1
            
        L, R = res
        return s[L: R + 1] if resLen != float('inf') else ''

        