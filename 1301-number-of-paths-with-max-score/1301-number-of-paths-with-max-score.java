class Solution {
    public int[] pathsWithMaxScore(List<String> board) {
        int mod = 1_000_000_007;
        int n = board.size();
        int[][] maxSum = new int[n][n];
        int[][] paths = new int[n][n];

        for (int[] row : maxSum) {
            Arrays.fill(row, -1);
        }

        maxSum[n - 1][n - 1] = 0;
        paths[n - 1][n - 1] = 1;

        int[][] dirs = {{1, 0}, {0, 1}, {1, 1}};

        for (int r = n - 1; r >= 0; r--) {
            String row = board.get(r);
            for (int c = n - 1; c >= 0; c--) {
                char ch = row.charAt(c);
                if (ch == 'S' || ch == 'X') {
                    continue;
                }

                int best = -1;
                int ways = 0;

                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    if (nr < n && nc < n && maxSum[nr][nc] != -1) {
                        if (maxSum[nr][nc] > best) {
                            best = maxSum[nr][nc];
                            ways = paths[nr][nc];
                        } else if (maxSum[nr][nc] == best) {
                            ways = (ways + paths[nr][nc]) % mod;
                        }
                    }
                }

                if (best != -1) {
                    int val = (ch == 'E') ? 0 : (ch - '0');
                    maxSum[r][c] = best + val;
                    paths[r][c] = ways;
                }
            }
        }

        if (maxSum[0][0] == -1) {
            return new int[]{0, 0};
        }
        return new int[]{maxSum[0][0], paths[0][0]};
    }
}