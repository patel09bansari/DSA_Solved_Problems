class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long available = (long) r - l + 1;
        long maxLen = 2 * available - 1;

        if (n < 3 || l == r || n > maxLen) {
            return new int[]{-1};
        }

        int decLen = (int) Math.min(available, n - 1);
        int incLen = n - decLen + 1;

        int[] res = new int[n];
        int idx = 0;

        // Strictly increasing part ending at peak r
        int start = r - (incLen - 1);
        for (int i = 0; i < incLen; i++) {
            res[idx++] = start + i;
        }

        // Strictly decreasing part starting right after peak r
        for (int i = 1; i < decLen; i++) {
            res[idx++] = r - i;
        }

        return res;
    }
}