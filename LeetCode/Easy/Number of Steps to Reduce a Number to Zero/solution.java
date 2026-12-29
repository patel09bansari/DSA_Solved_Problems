class Solution {
    public int numberOfSteps(int num) {
        if (num == 0) {
            return 0; // Base case
        }
        if (num % 2 == 0) {
            return 1 + numberOfSteps(num / 2); // Even
        } else {
            return 1 + numberOfSteps(num - 1); // Odd
        }
    }
}