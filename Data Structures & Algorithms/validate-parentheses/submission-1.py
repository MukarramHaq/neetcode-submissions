class Solution:
    def isValid(self, s: str) -> bool:
        stack = []

        for c in s:
            if c == '(' or c == '[' or c == '{':
                stack.append(c)
            else:
                if not stack:
                    return False
                if stack[-1] == '(' and c == ')':
                    stack.pop()
                elif stack[-1] == '{' and c == '}':
                    stack.pop()
                elif stack[-1] == '[' and c == ']':
                    stack.pop()
                else:
                    return False
        print(stack)
        if not stack:
            return True
        
        return False
