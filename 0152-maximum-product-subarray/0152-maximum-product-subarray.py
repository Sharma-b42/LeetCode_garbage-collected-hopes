class Solution:
    def maxProduct(self, nums: list[int]) -> int:
        curr_max = curr_min = best = nums[0]

        for x in nums[1:]:
            if x < 0:
                curr_max, curr_min = curr_min, curr_max

            curr_max = max(x, curr_max * x)
            curr_min = min(x, curr_min * x)
            best = max(best, curr_max)

        return best
