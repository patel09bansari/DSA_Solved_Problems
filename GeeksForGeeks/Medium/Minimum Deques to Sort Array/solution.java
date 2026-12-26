import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if (n <= 1) return n;

        // Store (value, originalIndex)
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Sort by value ascending
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[0]));

        int deques = 1;
        boolean decreasing = true;

        for (int i = 1; i < n; i++) {
            int prev = pairs[i - 1][1];
            int curr = pairs[i][1];

            if (decreasing) {
                if (curr > prev) {
                    decreasing = false; // Passed the bottom of the V
                }
            } else {
                if (curr < prev) {
                    deques++;           // Start a new deque at curr
                    decreasing = true;
                }
            }
        }

        return deques;
    }
}