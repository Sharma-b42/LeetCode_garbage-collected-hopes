class Solution:
    def maxProfit(self, n: int, edges: list[list[int]], score: list[int]) -> int:
        if not edges:
            score.sort()
            return sum((i + 1) * s for i, s in enumerate(score))

        prereq = [0] * n
        for u, v in edges:
            prereq[v] |= 1 << u

        full = (1 << n) - 1
        dp = [-1] * (1 << n)
        dp[0] = 0

        for mask in range(1 << n):
            cur = dp[mask]
            if cur == -1:
                continue
            pos = mask.bit_count() + 1
            rem = full ^ mask
            while rem:
                bit = rem & -rem
                rem ^= bit
                i = bit.bit_length() - 1
                if (mask & prereq[i]) == prereq[i]:
                    nxt = mask | bit
                    val = cur + pos * score[i]
                    if val > dp[nxt]:
                        dp[nxt] = val

        return dp[full]
   