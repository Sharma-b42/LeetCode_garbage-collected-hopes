class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        Map<Integer, Deque<Integer>> adj = new HashMap<>(m);
        Map<Integer, Integer> degreeDiff = new HashMap<>(m); // outDegree - inDegree

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            degreeDiff.merge(u, 1, Integer::sum);
            degreeDiff.merge(v, -1, Integer::sum);
        }

        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degreeDiff.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        int[][] result = new int[m][2];
        int idx = m - 1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);
        int prev = -1;
        boolean hasPrev = false;

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                stack.pop();
                if (hasPrev) {
                    result[idx][0] = curr;
                    result[idx][1] = prev;
                    idx--;
                }
                prev = curr;
                hasPrev = true;
            }
        }

        return result;
    }
}