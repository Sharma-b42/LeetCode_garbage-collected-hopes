class Solution:
    def coinChange(self, coins: list[int], amount: int) -> int:
        sentinel = amount + 1
        dp = [sentinel] * sentinel
        dp[0] = 0

        for coin in coins:
            for a in range(coin, amount + 1):
                cand = dp[a - coin] + 1
                if cand < dp[a]:
                    dp[a] = cand

        return dp[amount] if dp[amount] != sentinel else -1
