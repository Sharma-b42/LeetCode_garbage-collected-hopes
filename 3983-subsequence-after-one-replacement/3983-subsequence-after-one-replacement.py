class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        m, n = len(s), len(t)
        if m > n:
            return False

        pref = [n + 1] * (m + 1)
        pref[0] = 0
        t_idx = 0
        for i, ch in enumerate(s):
            while t_idx < n and t[t_idx] != ch:
                t_idx += 1
            if t_idx == n:
                break
            t_idx += 1
            pref[i + 1] = t_idx

        if pref[m] <= n:
            return True

        suff = [-1] * (m + 1)
        suff[m] = n
        t_idx = n - 1
        for i in range(m - 1, -1, -1):
            ch = s[i]
            while t_idx >= 0 and t[t_idx] != ch:
                t_idx -= 1
            if t_idx < 0:
                break
            suff[i] = t_idx
            t_idx -= 1

        return any(pref[i] + 1 <= suff[i + 1] for i in range(m))