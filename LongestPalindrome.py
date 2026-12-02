class Solution:
    def longestPalindrome(self, s: str) -> str:
        if not s:
            return ""

        start = 0
        maxlen = 1

        for i in range(len(s)):
            # Odd-length palindrome
            left = i
            right = i

            while left >= 0 and right < len(s) and s[left] == s[right]:
                if right - left + 1 > maxlen:
                    maxlen = right - left + 1
                    start = left

                left -= 1
                right += 1

            # Even-length palindrome
            left = i
            right = i + 1

            while left >= 0 and right < len(s) and s[left] == s[right]:
                if right - left + 1 > maxlen:
                    maxlen = right - left + 1
                    start = left

                left -= 1
                right += 1

        return s[start:start + maxlen]
