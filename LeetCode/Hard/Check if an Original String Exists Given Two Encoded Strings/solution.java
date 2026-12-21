class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        boolean[][][] visited = new boolean[n + 1][m + 1][2000];
        return dfs(s1, s2, 0, 0, 0, visited);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, boolean[][][] visited) {
        int n = s1.length(), m = s2.length();
        if (i == n && j == m) return diff == 0;
        if (visited[i][j][diff + 1000]) return false;
        visited[i][j][diff + 1000] = true;

        // Expand digit(s) in s1 when s1 is behind or tied
        if (diff <= 0 && i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, visited)) return true;
            }
            return false;
        }

        // Expand digit(s) in s2 when s2 is behind or tied
        if (diff >= 0 && j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, visited)) return true;
            }
            return false;
        }

        // Match letters when both sides are aligned
        if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                return dfs(s1, s2, i + 1, j + 1, 0, visited);
            }
            return false;
        }

        // Advance the side that is currently behind by one letter
        if (diff < 0) {
            return i < n && dfs(s1, s2, i + 1, j, diff + 1, visited);
        }
        return j < m && dfs(s1, s2, i, j + 1, diff - 1, visited);
    }
}