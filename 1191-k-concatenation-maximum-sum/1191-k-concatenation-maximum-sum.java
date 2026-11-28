class Solution {
    public int kConcatenationMaxSum(int[] arr, int k) {
        int mod = 1_000_000_007;
        int n = arr.length;
        long totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        long maxSub = 0;
        long currMax = 0;
        int loops = (k == 1) ? 1 : 2;

        for (int i = 0; i < n * loops; i++) {
            int val = arr[i % n];
            currMax = Math.max(0, currMax + val);
            maxSub = Math.max(maxSub, currMax);
        }

        if (k > 2 && totalSum > 0) {
            maxSub += (k - 2) * totalSum;
        }

        return (int) (maxSub % mod);
    }
}