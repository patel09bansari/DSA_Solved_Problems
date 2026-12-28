class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Record coverage of existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Greedily place additional bulbs (each covers 3 positions: i, i+1, i+2)
        int added = 0;
        int active = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];
            if (active == 0) {
                added++;
                if (i + 1 < n) active += diff[i + 1];
                if (i + 2 < n) active += diff[i + 2];
                i += 3;
            } else {
                i++;
            }
        }

        return added;
    }
}