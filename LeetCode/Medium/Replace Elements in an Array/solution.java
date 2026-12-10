class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Using an array for O(1) lookup since values <= 10^6
        int[] pos = new int[1000001];
        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int idx = pos[oldVal];

            nums[idx] = newVal;
            pos[newVal] = idx;
        }

        return nums;
    }
}