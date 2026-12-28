class Solution:
    def minLights(self, lights: list[int]) -> int:
        n = len(lights)
        diff = [0] * (n + 1)

        for i, v in enumerate(lights):
            if v > 0:
                l = max(0, i - v)
                r = min(n - 1, i + v)
                diff[l] += 1
                diff[r + 1] -= 1

        cov = 0
        covered_until = -1
        added = 0

        for i in range(n):
            cov += diff[i]
            if cov == 0 and i > covered_until:
                added += 1
                covered_until = i + 2

        return added
