class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int v = adj.size();
        int[] color = new int[v];
        return solve(0, adj, color, m, v);
    }

    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int m, int v) {
        if (node == v) {
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(node, adj, color, c)) {
                color[node] = c;
                if (solve(node + 1, adj, color, m, v)) {
                    return true;
                }
                color[node] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int c) {
        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == c) {
                return false;
            }
        }
        return true;
    }
}