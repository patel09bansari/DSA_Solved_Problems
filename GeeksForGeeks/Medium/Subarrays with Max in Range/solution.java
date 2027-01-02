class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        // Subarrays with max in [l, r] = (max <= r) - (max <= l - 1)
        return (int) (countAtMost(arr, r) - countAtMost(arr, l - 1));
    }

    // Counts subarrays where every element is <= bound
    private long countAtMost(int[] arr, int bound) {
        long count = 0;
        long streak = 0; // Length of current contiguous block <= bound

        for (int num : arr) {
            if (num <= bound) {
                streak++;          // Extend the valid block
                count += streak;   // Add all new subarrays ending at num
            } else {
                streak = 0;        // Reset streak if element exceeds bound
            }
        }
        return count;
    }
}