import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);
        int n = times.length;
        int total = 0;

        while (n > 3) {
            int option1 = 2 * times[0] + times[n - 2] + times[n - 1];
            int option2 = times[0] + 2 * times[1] + times[n - 1];
            total += Math.min(option1, option2);
            n -= 2;
        }

        if (n == 3) {
            total += times[0] + times[1] + times[2];
        } else if (n == 2) {
            total += times[1];
        } else if (n == 1) {
            total += times[0];
        }

        return total;
    }
}