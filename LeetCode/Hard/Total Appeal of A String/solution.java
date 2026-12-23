import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        
        long total = 0;
        long curr = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            curr += i - lastPos[ch];
            lastPos[ch] = i;
            total += curr;
        }
        
        return total;
    }
}