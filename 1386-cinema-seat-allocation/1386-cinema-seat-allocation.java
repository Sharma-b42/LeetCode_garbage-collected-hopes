class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Integer> rowMasks = new HashMap<>();

        for (int[] seat : reservedSeats) {
            int col = seat[1];
            if (col >= 2 && col <= 9) {
                rowMasks.merge(seat[0], 1 << (col - 2), (oldVal, bit) -> oldVal | bit);
            }
        }

        int total = 2 * (n - rowMasks.size());
        int left = 0b00001111;   // seats 2, 3, 4, 5
        int mid = 0b00111100;    // seats 4, 5, 6, 7
        int right = 0b11110000;  // seats 6, 7, 8, 9

        for (int mask : rowMasks.values()) {
            if (mask == 0) {
                total += 2;
            } else if ((mask & left) == 0 || (mask & mid) == 0 || (mask & right) == 0) {
                total += 1;
            }
        }

        return total;
    }
}