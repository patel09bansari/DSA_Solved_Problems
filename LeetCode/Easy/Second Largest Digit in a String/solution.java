class Solution {
    public int secondHighest(String s) {
        int first = -1;  // Largest distinct digit seen so far
        int second = -1; // Second largest distinct digit seen so far

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Check if the character is a numerical digit
            if (c >= '0' && c <= '9') {
                int d = c - '0'; // Convert char digit to int

                if (d > first) {
                    second = first; // Demote previous largest to second
                    first = d;      // Update largest
                } else if (d > second && d < first) {
                    second = d;     // Update second largest (skip duplicates of first)
                }
            }
        }

        return second;
    }
}