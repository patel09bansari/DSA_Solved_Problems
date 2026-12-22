class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int toRemove = distinct - k;
        int deletions = 0;
        for (int f : freq) {
            if (toRemove <= 0) break;
            if (f > 0) {
                deletions += f;
                toRemove--;
            }
        }

        return deletions;
    }
}