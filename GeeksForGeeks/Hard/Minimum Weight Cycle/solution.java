import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int minCycle = Integer.MAX_VALUE;

        // Collect all unique undirected edges (u < v)
        List<int[]> edges = new ArrayList<>();
        for (int u = 0; u < V; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (u < v) {
                    edges.add(new int[]{u, v, w});
                }
            }
        }

        // For each edge, find shortest alternate path between u and v
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            int altPath = dijkstra(V, adj, u, v, w);
            if (altPath != Integer.MAX_VALUE) {
                minCycle = Math.min(minCycle, w + altPath);
            }
        }

        return minCycle;
    }

    private int dijkstra(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, 
                         int src, int dest, int blockedWeight) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        boolean skippedOnce = false;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > dist[u]) continue;
            if (u == dest) return d;

            for (ArrayList<Integer> neighbor : adj.get(u)) {
                int v = neighbor.get(0);
                int w = neighbor.get(1);

                // Skip the specific edge (src, dest) with weight blockedWeight once
                if (!skippedOnce && ((u == src && v == dest) || (u == dest && v == src)) && w == blockedWeight) {
                    skippedOnce = true;
                    continue;
                }

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        return Integer.MAX_VALUE;
    }
}