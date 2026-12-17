class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) return n; // Any array of length <= 3 can be made arithmetic in 1 change

        // 1. left[i]: longest arithmetic subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // 2. right[i]: longest arithmetic subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        // 3. Evaluate replacing nums[i] for every index i
        for (int i = 0; i < n; i++) {
            // Option A: Extend left subarray by changing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Option B: Extend right subarray by changing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Option C: Bridge left and right subarrays by changing nums[i]
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int d = gap / 2;
                    int lLen = 1;
                    int rLen = 1;

                    if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                        lLen = left[i - 1];
                    }
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                        rLen = right[i + 1];
                    }

                    ans = Math.max(ans, lLen + 1 + rLen);
                }
            }
        }

        return ans;
    }
}