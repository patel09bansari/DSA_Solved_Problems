class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int minCycle = Integer.MAX_VALUE;

        for (int start = 0; start < V; start++) {
            int[] dist = new int[V];
            int[] parent = new int[V];
            Arrays.fill(dist, -1);
            Arrays.fill(parent, -1);

            Queue<Integer> q = new ArrayDeque<>();
            dist[start] = 0;
            q.offer(start);

            while (!q.isEmpty()) {
                int u = q.poll();

                // Pruning: cannot find a cycle shorter than minCycle from deeper levels
                if (dist[u] * 2 + 1 >= minCycle) continue;

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        q.offer(v);
                    } else if (v != parent[u]) {
                        minCycle = Math.min(minCycle, dist[u] + dist[v] + 1);
                    }
                }
            }

            // 3 is the smallest possible cycle in an undirected simple graph
            if (minCycle == 3) return 3;
        }

        return minCycle == Integer.MAX_VALUE ? -1 : minCycle;
    }
}