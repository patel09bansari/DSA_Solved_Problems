import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(
            ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {

        int V = adj.size();
        // dist[i] stores the shortest distance from node i to dest (1-based indexing)
        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[dest] = 0;

        // Min-heap storing {distance, node}
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];

            if (d > dist[u]) continue;

            // Adjacency list is 1-based, while Java ArrayList is 0-based
            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        // If src is unreachable from dest
        if (dist[src] == Long.MAX_VALUE) {
            ArrayList<Integer> res = new ArrayList<>();
            res.add(-1);
            return res;
        }

        // Greedy forward reconstruction for lexicographically smallest path
        ArrayList<Integer> path = new ArrayList<>();
        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int nextNode = Integer.MAX_VALUE;
            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[v] != Long.MAX_VALUE && w + dist[v] == dist[curr]) {
                    if (v < nextNode) {
                        nextNode = v;
                    }
                }
            }
            curr = nextNode;
            path.add(curr);
        }

        return path;
    }
}