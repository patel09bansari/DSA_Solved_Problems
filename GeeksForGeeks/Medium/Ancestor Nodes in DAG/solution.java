import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        Queue<Integer> queue = new ArrayDeque<>();

        // Iterate u from 0 to V - 1 so ancestors are added in ascending order
        for (int u = 0; u < V; u++) {
            boolean[] visited = new boolean[V];
            visited[u] = true;
            queue.offer(u);

            while (!queue.isEmpty()) {
                int curr = queue.poll();

                for (int next : adj.get(curr)) {
                    if (!visited[next]) {
                        visited[next] = true;
                        ans.get(next).add(u);
                        queue.offer(next);
                    }
                }
            }
        }

        return ans;
    }
}