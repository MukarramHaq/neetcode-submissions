class Solution:

    def encode(self, strs: List[str]) -> str:

        # This function converts a list of strings into a string
        # ["Hello", "World"]
        # THe line below will give us Hello#World
        # Calculate the length of each string in the list and place it before every word
        # '5#Hello5#World'
        res = ""
        for s in strs:
            res += str(len(s)) + "#" + s
        print(res)
        return res

    def decode(self, s: str) -> List[str]:

        # This functions converts the string back to the list of strings
        decodedString = []
        # 5#Hello5#World
        i = 0
        while i < len(s):
            j = i
            while s[j] != '#':
                j += 1
            length = int(s[i:j])
            i = j + 1
            j = i + length
            decodedString.append(s[i:j])
            i = j

        
        print(decodedString)

        return decodedString