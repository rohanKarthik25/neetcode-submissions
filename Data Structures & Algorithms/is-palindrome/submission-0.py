class Solution:
    def isPalindrome(self, s: str) -> bool:
        out = ""
        for i in s:
            if i.isalnum():
                out = out + i.lower()
        if out == out[-1::-1]:
            return True
        return False        