import java.util.*;

class Solution {
    // Function to find the level of node x.
    int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();
        if (x >= V) return -1;

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == x) {
                    return level;
                }

                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
            level++;
        }

        return -1; // x is not reachable from vertex 0
    }
}