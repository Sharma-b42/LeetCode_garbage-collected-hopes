class Solution {
    public int catMouseGame(int[][] graph) {
        int n = graph.length;
        int[][][] color = new int[n][n][2];
        int[][][] degree = new int[n][n][2];

        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                degree[m][c][0] = graph[m].length;
                degree[m][c][1] = graph[c].length;
                for (int next : graph[c]) {
                    if (next == 0) {
                        degree[m][c][1]--;
                        break;
                    }
                }
            }
        }

        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 1; i < n; i++) {
            for (int t = 0; t < 2; t++) {
                color[0][i][t] = 1;
                queue.offer(new int[]{0, i, t, 1});

                color[i][i][t] = 2;
                queue.offer(new int[]{i, i, t, 2});
            }
        }

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int m = curr[0], c = curr[1], t = curr[2], res = curr[3];

            if (t == 0) {
                for (int prevC : graph[c]) {
                    if (prevC == 0 || color[m][prevC][1] != 0) {
                        continue;
                    }
                    if (res == 2 || --degree[m][prevC][1] == 0) {
                        color[m][prevC][1] = res;
                        queue.offer(new int[]{m, prevC, 1, res});
                    }
                }
            } else {
                for (int prevM : graph[m]) {
                    if (color[prevM][c][0] != 0) {
                        continue;
                    }
                    if (res == 1 || --degree[prevM][c][0] == 0) {
                        color[prevM][c][0] = res;
                        queue.offer(new int[]{prevM, c, 0, res});
                    }
                }
            }
        }

        return color[1][2][0];
    }
}