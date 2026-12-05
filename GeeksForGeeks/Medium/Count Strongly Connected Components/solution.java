import java.util.*;

class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        Deque<Integer> finishOrder = new ArrayDeque<>();

        // Step 1: Iterative DFS to record vertices in order of finish time
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfsOrder(i, adj, visited, finishOrder);
            }
        }

        // Step 2: Build the transposed (reversed) graph
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            revAdj.add(new ArrayList<>());
        }
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        // Step 3: Process vertices in reverse finish order on the transposed graph
        Arrays.fill(visited, false);
        int sccCount = 0;

        while (!finishOrder.isEmpty()) {
            int node = finishOrder.pop();
            if (!visited[node]) {
                sccCount++;
                dfsTraverse(node, revAdj, visited);
            }
        }

        return sccCount;
    }

    // Iterative post-order DFS to capture finish times safely for V <= 10^5
    private void dfsOrder(int start, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Deque<Integer> finishOrder) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] edgeIdx = new int[adj.size()];

        visited[start] = true;
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            ArrayList<Integer> neighbors = adj.get(u);

            if (edgeIdx[u] < neighbors.size()) {
                int v = neighbors.get(edgeIdx[u]++);
                if (!visited[v]) {
                    visited[v] = true;
                    stack.push(v);
                }
            } else {
                stack.pop();
                finishOrder.push(u);
            }
        }
    }

    // Standard iterative DFS to mark all nodes in the current SCC
    private void dfsTraverse(int start, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited) {
        Deque<Integer> stack = new ArrayDeque<>();
        visited[start] = true;
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.pop();
            for (int v : revAdj.get(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    stack.push(v);
                }
            }
        }
    }
}