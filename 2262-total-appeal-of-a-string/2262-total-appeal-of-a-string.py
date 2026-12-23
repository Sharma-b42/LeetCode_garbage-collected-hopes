class Solution:
    def appealSum(self, s: str) -> int:
        last = [-1] * 26
        total = 0
        curr = 0
        base = ord("a")

        for i, ch in enumerate(s):
            idx = ord(ch) - base
            curr += i - last[idx]
            total += curr
            last[idx] = i

        return total
