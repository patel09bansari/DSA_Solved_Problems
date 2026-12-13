import java.util.*;

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] visitTime = new int[n];
        int time = 1;
        int maxLen = -1;

        for (int i = 0; i < n; i++) {
            if (visitTime[i] != 0) continue;

            int startTime = time;
            int curr = i;

            while (curr != -1 && visitTime[curr] == 0) {
                visitTime[curr] = time++;
                curr = adj.get(curr).isEmpty() ? -1 : adj.get(curr).get(0);
            }

            // If curr was visited during the *current* traversal, a cycle is found
            if (curr != -1 && visitTime[curr] >= startTime) {
                maxLen = Math.max(maxLen, time - visitTime[curr]);
            }
        }

        return maxLen;
    }
}