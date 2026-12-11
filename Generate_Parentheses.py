# LeetCode - Generate Parentheses
# Time: O(4^n / sqrt(n)) output combinations; recursion depth O(n).

class Solution:
    def generateParenthesis(self, n):
        result = []

        def solve(s, open_count, close_count):
            if len(s) == 2 * n:
                result.append(s)
                return

            if open_count < n:
                solve(s + "(", open_count + 1, close_count)

            if close_count < open_count:
                solve(s + ")", open_count, close_count + 1)

        solve("", 0, 0)
        return result
