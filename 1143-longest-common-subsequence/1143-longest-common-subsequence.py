class Solution:
    def longestCommonSubsequence(self, text1: str, text2: str) -> int:
        if len(text1) < len(text2):
            text1, text2 = text2, text1

        n = len(text2)
        dp = [0] * (n + 1)

        for ch1 in text1:
            prev_diag = 0
            for j, ch2 in enumerate(text2, 1):
                temp = dp[j]
                if ch1 == ch2:
                    dp[j] = prev_diag + 1
                elif dp[j - 1] > dp[j]:
                    dp[j] = dp[j - 1]
                prev_diag = temp

        return dp[n]
