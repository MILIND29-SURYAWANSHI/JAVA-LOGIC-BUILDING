class Solution:
    def solveSudoku(self, board):
        rows = [0] * 9
        cols = [0] * 9
        boxes = [0] * 9
        empty = []
        full = (1 << 9) - 1

        # Build row, column, and box bitmasks.
        for r in range(9):
            for c in range(9):
                value = board[r][c]
                if value == '.':
                    empty.append((r, c))
                else:
                    bit = 1 << (int(value) - 1)
                    box = (r // 3) * 3 + (c // 3)
                    rows[r] |= bit
                    cols[c] |= bit
                    boxes[box] |= bit

        def backtrack(pos):
            if pos == len(empty):
                return True

            # Choose the empty cell with the fewest possible digits.
            best = pos
            best_mask = 0
            min_count = 10

            for i in range(pos, len(empty)):
                r, c = empty[i]
                box = (r // 3) * 3 + (c // 3)
                mask = full & ~(rows[r] | cols[c] | boxes[box])
                count = bin(mask).count('1')

                if count < min_count:
                    min_count = count
                    best = i
                    best_mask = mask

                if count == 0:
                    return False
                if count == 1:
                    break

            empty[pos], empty[best] = empty[best], empty[pos]

            r, c = empty[pos]
            box = (r // 3) * 3 + (c // 3)
            mask = full & ~(rows[r] | cols[c] | boxes[box])

            while mask:
                bit = mask & -mask
                mask -= bit
                digit = bit.bit_length()

                board[r][c] = str(digit)
                rows[r] |= bit
                cols[c] |= bit
                boxes[box] |= bit

                if backtrack(pos + 1):
                    return True

                rows[r] ^= bit
                cols[c] ^= bit
                boxes[box] ^= bit
                board[r][c] = '.'

            empty[pos], empty[best] = empty[best], empty[pos]
            return False

        backtrack(0)
