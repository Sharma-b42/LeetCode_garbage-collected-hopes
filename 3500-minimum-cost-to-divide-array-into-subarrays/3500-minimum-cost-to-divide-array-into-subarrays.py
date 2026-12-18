class Solution:
    def minimumCost(self, nums: list[int], cost: list[int], k: int) -> int:
        n = len(nums)
        P = [0] * (n + 1)
        C = [0] * (n + 1)

        for i in range(n):
            P[i + 1] = P[i] + nums[i]
            C[i + 1] = C[i] + cost[i]

        total_cost = C[n]
        dp = [float("inf")] * (n + 1)
        dp[0] = 0

        for r in range(1, n + 1):
            pr, cr = P[r], C[r]
            best = float("inf")
            for l in range(r):
                val = dp[l] + pr * (cr - C[l]) + k * (total_cost - C[l])
                if val < best:
                    best = val
            dp[r] = best

        return int(dp[n])
