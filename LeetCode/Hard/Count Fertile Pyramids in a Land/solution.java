class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Count standard pyramidal plots (bottom-up DP)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n && grid[r + 1][c] == 1) {
                        dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    } else {
                        dp[r][c] = 1;
                    }
                    total += dp[r][c] - 1;
                }
            }
        }

        // 2. Count inverse pyramidal plots (top-down DP)
        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n && grid[r - 1][c] == 1) {
                        invDp[r][c] = 1 + Math.min(invDp[r - 1][c - 1], invDp[r - 1][c + 1]);
                    } else {
                        invDp[r][c] = 1;
                    }
                    total += invDp[r][c] - 1;
                }
            }
        }

        return total;
    }
}