class Solution:
    def numSquares(self, n: int) -> int:
        dp = [0] + [n] * n

        for i in range(1, n + 1):
            j = 1
            best = dp[i]
            while j * j <= i:
                cand = dp[i - j * j] + 1
                if cand < best:
                    best = cand
                j += 1
            dp[i] = best

        return dp[n]
     