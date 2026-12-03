class Solution(object):
    def reverse(self, x):
        rev = 0
        sign = 1

        if x < 0:
            sign = -1
            x = -x

        # Maximum allowed value depends on the sign
        limit = 2147483647 if sign == 1 else 2147483648

        while x > 0:
            digit = x % 10

            # Check before adding the digit
            if rev > limit // 10 or (rev == limit // 10 and digit > limit % 10):
                return 0

            rev = rev * 10 + digit
            x = x // 10

        return rev * sign
