from collections import defaultdict


class Solution:
    def subarraySum(self, nums: list[int], k: int) -> int:
        counts: dict[int, int] = defaultdict(int)
        counts[0] = 1

        prefix = 0
        total = 0

        for num in nums:
            prefix += num
            total += counts[prefix - k]
            counts[prefix] += 1

        return total
