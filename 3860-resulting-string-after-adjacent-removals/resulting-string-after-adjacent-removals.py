class Solution:
    def resultingString(self, s: str) -> str:
        stack = []
        for ch in s:
            if stack:
                diff = abs(ord(stack[-1]) - ord(ch))
                if diff == 1 or diff == 25:
                    stack.pop()
                    continue
            stack.append(ch)
        return ''.join(stack)
        # for i in range(0, len(s), 2):
        #     if (s[i] == 'a' and s[i + 1] == 'z') or (s[i] == 'z' and s[i + 1] == 'a') or (abs(ord(s[i]) - ord(s[i + 1]) == 1):
        #         continue
        #     else:
        #         return s[i:]
