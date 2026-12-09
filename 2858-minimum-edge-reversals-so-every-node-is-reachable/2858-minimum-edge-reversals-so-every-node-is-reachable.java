class Solution {
    public int[] minEdgeReversals(int n, int[][] edges) {
        int m = 2 * (n - 1);
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] to = new int[m];
        int[] cost = new int[m];
        int[] next = new int[m];

        int edgeIdx = 0;
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            to[edgeIdx] = v;
            cost[edgeIdx] = 0;
            next[edgeIdx] = head[u];
            head[u] = edgeIdx++;

            to[edgeIdx] = u;
            cost[edgeIdx] = 1;
            next[edgeIdx] = head[v];
            head[v] = edgeIdx++;
        }

        int[] order = new int[n];
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        int front = 0;
        int back = 0;
        order[back++] = 0;

        int rootCost = 0;
        while (front < back) {
            int u = order[front++];
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (v != parent[u]) {
                    parent[v] = u;
                    rootCost += cost[e];
                    order[back++] = v;
                }
            }
        }

        int[] answer = new int[n];
        answer[0] = rootCost;

        for (int i = 0; i < n; i++) {
            int u = order[i];
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                if (v != parent[u]) {
                    answer[v] = answer[u] + (cost[e] == 0 ? 1 : -1);
                }
            }
        }

        return answer;
    }
}