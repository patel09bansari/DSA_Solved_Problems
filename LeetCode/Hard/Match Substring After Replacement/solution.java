class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        // canMatch[a][b] is true if character 'a' can become 'b'
        boolean[][] canMatch = new boolean[128][128];
        
        // Every character can match itself (zero replacements)
        for (int i = 0; i < 128; i++) {
            canMatch[i][i] = true;
        }

        // Record allowed single-step replacements
        for (char[] map : mappings) {
            canMatch[map[0]][map[1]] = true;
        }

        // Check every possible substring window of length m in s
        for (int i = 0; i <= n - m; i++) {
            boolean possible = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                if (!canMatch[subChar][sChar]) {
                    possible = false;
                    break;
                }
            }
            if (possible) {
                return true;
            }
        }

        return false;
    }
}