class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] multiples = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] > 0) {
                for (int m = f; m <= n; m += f) {
                    multiples[f] += freq[m];
                }
            }
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remBudget = budget;
        long totalCopies = 0;

        for (int[] item : items) {
            long price = item[1];
            if (price > 2 * minPrice) {
                break;
            }
            long pairs = multiples[item[0]] - 1;
            if (pairs > 0) {
                long take = Math.min(pairs, remBudget / price);
                totalCopies += take * 2;
                remBudget -= take * price;
            }
        }

        totalCopies += remBudget / minPrice;
        return (int) totalCopies;
    }
}