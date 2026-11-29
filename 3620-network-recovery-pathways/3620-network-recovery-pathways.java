class Solution {
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        List<int[]>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        int[] indegree = new int[n];
        int maxCost = 0;

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            int cost = e[2];
            if (online[u] && online[v]) {
                adj[u].add(new int[]{v, cost});
                indegree[v]++;
                maxCost = Math.max(maxCost, cost);
            }
        }

        List<Integer> topo = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (online[i] && indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            topo.add(u);
            for (int[] edge : adj[u]) {
                if (--indegree[edge[0]] == 0) {
                    q.offer(edge[0]);
                }
            }
        }

        int low = 0;
        int high = maxCost;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (canReach(n, adj, topo, mid, k)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    private boolean canReach(int n, List<int[]>[] adj, List<Integer> topo, int minEdge, long k) {
        long inf = Long.MAX_VALUE / 2;
        long[] dist = new long[n];
        Arrays.fill(dist, inf);
        dist[0] = 0;

        for (int u : topo) {
            if (dist[u] > k) {
                continue;
            }
            for (int[] edge : adj[u]) {
                int v = edge[0];
                int cost = edge[1];
                if (cost >= minEdge && dist[u] + cost < dist[v]) {
                    dist[v] = dist[u] + cost;
                }
            }
        }

        return dist[n - 1] <= k;
    }
}