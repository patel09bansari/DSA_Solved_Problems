class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        // Min-heap storing {weight, vertex}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // Start from vertex 0 with 0 edge weight
        pq.offer(new int[]{0, 0});

        int totalWeight = 0;
        int edgesIncluded = 0;

        while (!pq.isEmpty() && edgesIncluded < V) {
            int[] curr = pq.poll();
            int weight = curr[0];
            int u = curr[1];

            // Skip if vertex is already part of the MST
            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            totalWeight += weight;
            edgesIncluded++;

            // Push all unvisited neighbors into the priority queue
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[v]) {
                    pq.offer(new int[]{edgeWeight, v});
                }
            }
        }

        return totalWeight;
    }
}