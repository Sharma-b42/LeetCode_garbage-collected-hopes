from functools import cache


class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        m, n = len(s1), len(s2)

        @cache
        def dfs(i: int, j: int, diff: int) -> bool:
            if i == m and j == n:
                return diff == 0

            # Expand digit run in s1 (adds wildcard length to s1)
            if i < m and s1[i].isdigit():
                val = 0
                for k in range(i, m):
                    if not s1[k].isdigit():
                        break
                    val = val * 10 + int(s1[k])
                    if dfs(k + 1, j, diff + val):
                        return True
                return False

            # Expand digit run in s2 (adds wildcard length to s2)
            if j < n and s2[j].isdigit():
                val = 0
                for k in range(j, n):
                    if not s2[k].isdigit():
                        break
                    val = val * 10 + int(s2[k])
                    if dfs(i, k + 1, diff - val):
                        return True
                return False

            # Both current positions are letters (or one string is exhausted)
            if diff == 0:
                if i < m and j < n and s1[i] == s2[j]:
                    return dfs(i + 1, j + 1, 0)
                return False
            if diff > 0:
                return j < n and dfs(i, j + 1, diff - 1)
            return i < m and dfs(i + 1, j, diff + 1)

        return dfs(0, 0, 0)
