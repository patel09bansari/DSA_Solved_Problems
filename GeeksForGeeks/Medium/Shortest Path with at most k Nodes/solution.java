import java.util.*;

class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // At most k intermediate nodes = at most k + 1 edges
        for (int i = 0; i <= k; i++) {
            int[] temp = Arrays.copyOf(dist, V);
            boolean updated = false;

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < temp[v]) {
                    temp[v] = dist[u] + w;
                    updated = true;
                }
            }

            dist = temp;
            // Early exit if no distances improved in this round
            if (!updated) break;
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}