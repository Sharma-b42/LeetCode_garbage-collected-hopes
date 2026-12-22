class Solution:
    def jump(self, nums: list[int]) -> int:
        jumps = 0
        current_end = 0
        farthest = 0
        last = len(nums) - 1

        for i in range(last):
            if i + nums[i] > farthest:
                farthest = i + nums[i]
            if i == current_end:
                jumps += 1
                current_end = farthest
                if current_end >= last:
                    break

        return jumps
    