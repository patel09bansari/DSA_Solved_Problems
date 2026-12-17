class Solution {
    public boolean isTree(int V, int[][] edges) {
        // A tree with V vertices must have exactly V - 1 edges
        if (edges.length != V - 1) {
            return false;
        }

        int[] parent = new int[V];
        int[] rank = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // Self-loop cannot be in a tree
            if (u == v) {
                return false;
            }

            // If u and v are already connected, this edge forms a cycle (or is a duplicate)
            if (!union(u, v, parent, rank)) {
                return false;
            }
        }

        return true;
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent); // path compression
        }
        return parent[x];
    }

    private boolean union(int u, int v, int[] parent, int[] rank) {
        int rootU = find(u, parent);
        int rootV = find(v, parent);

        if (rootU == rootV) {
            return false;
        }

        // union by rank
        if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else if (rank[rootU] > rank[rootV]) {
            parent[rootV] = rootU;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }
        return true;
    }
}