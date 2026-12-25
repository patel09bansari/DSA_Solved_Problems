class Solution {
    private static final long MOD = 1_000_000_007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        long[] dp = new long[n + 1];
        long prod = 1;

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            prod = (prod * dp[i]) % MOD;
        }

        dp[k] = prod;

        for (int i = k + 1; i <= n; i++) {
            long numerator = (dp[i - 1] * dp[i - 1]) % MOD;
            long inv = modPow(dp[i - k - 1], MOD - 2);
            dp[i] = (numerator * inv) % MOD;
        }

        return (int) dp[n];
    }

    private long modPow(long base, long exp) {
        long result = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return result;
    }
}