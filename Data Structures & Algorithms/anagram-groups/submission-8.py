class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        # In the brackets its the default thing
        res = defaultdict(list) 
        for s in strs:
            # sorted(s) returns the characters of s in a sorted list
            # ''.join(...) joins that list of characters into
            # one string. The string before the join is the
            # separator and here '' means no separator
            sortedS = ''.join(sorted(s))
            # res[sortedS] gets the values of sortedS and appends the s to the list
            res[sortedS].append(s)

        return list(res.values())
