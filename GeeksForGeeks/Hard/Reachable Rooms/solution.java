class Solution {
    public int reachableRooms(int n, int[][] gates) {
        List<List<Integer>> adj = new ArrayList<>();
        List<List<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for (int[] gate : gates) {
            adj.get(gate[0]).add(gate[1]);
            revAdj.get(gate[1]).add(gate[0]);
        }

        // Step 1: Fill stack with vertices in order of finishing times
        boolean[] visited = new boolean[n + 1];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Find SCCs on reversed graph; track the last discovered SCC
        Arrays.fill(visited, false);
        int lastSccNode = -1;
        int lastSccSize = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                lastSccNode = node;
                lastSccSize = dfs2(node, revAdj, visited);
            }
        }

        // Step 3: Verify that lastSccNode can reach all nodes in the reversed graph
        // (which means all nodes can reach lastSccNode in the original graph)
        Arrays.fill(visited, false);
        int reachableCount = dfs2(lastSccNode, revAdj, visited);

        return reachableCount == n ? lastSccSize : 0;
    }

    private void dfs1(int u, List<List<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs1(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private int dfs2(int u, List<List<Integer>> revAdj, boolean[] visited) {
        visited[u] = true;
        int count = 1;
        for (int v : revAdj.get(u)) {
            if (!visited[v]) {
                count += dfs2(v, revAdj, visited);
            }
        }
        return count;
    }
}