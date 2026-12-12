class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<Integer> res = new ArrayList<>();

        if (V == 1) {
            res.add(0);
            return res;
        }

        int[] degree = new int[V];
        Queue<Integer> leaves = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();
            if (degree[i] == 1) {
                leaves.offer(i);
            }
        }

        int remaining = V;
        while (remaining > 2) {
            int size = leaves.size();
            remaining -= size;

            for (int i = 0; i < size; i++) {
                int leaf = leaves.poll();
                for (int neighbor : adj.get(leaf)) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        leaves.offer(neighbor);
                    }
                }
            }
        }

        res.addAll(leaves);
        return res;
    }
}