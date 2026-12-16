class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        // 1. Find a starting vertex with at least one edge
        int startNode = -1;
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty()) {
                startNode = i;
                break;
            }
        }

        // If there are no edges in the graph, it trivially has an Eulerian circuit
        if (startNode == -1) {
            return 2;
        }

        // 2. Run DFS to visit all reachable vertices from startNode
        dfs(startNode, adj, visited);

        // 3. Check if any vertex with edges was left unvisited (disconnected components)
        for (int i = 0; i < V; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) {
                return 0;
            }
        }

        // 4. Count vertices with an odd degree
        int oddDegreeCount = 0;
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                oddDegreeCount++;
            }
        }

        if (oddDegreeCount == 0) return 2; // Eulerian Circuit
        if (oddDegreeCount == 2) return 1; // Eulerian Path
        return 0;                          // Neither
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}