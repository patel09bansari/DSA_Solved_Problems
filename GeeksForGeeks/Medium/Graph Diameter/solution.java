class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int farthestNode = bfs(0, adj, V)[0];
        return bfs(farthestNode, adj, V)[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj, int V) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        visited[start] = true;

        int farthest = start;
        int distance = -1;

        while (!q.isEmpty()) {
            int size = q.size();
            distance++;
            for (int i = 0; i < size; i++) {
                int curr = q.poll();
                farthest = curr;
                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        q.add(neighbor);
                    }
                }
            }
        }

        return new int[]{farthest, distance};
    }
}