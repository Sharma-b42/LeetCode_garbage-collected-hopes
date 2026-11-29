class Solution {
    public int maximumPrimeDifference(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (!isPrime(nums[left])) {
            left++;
        }

        while (!isPrime(nums[right])) {
            right--;
        }

        return right - left;
    }

    private boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }
}