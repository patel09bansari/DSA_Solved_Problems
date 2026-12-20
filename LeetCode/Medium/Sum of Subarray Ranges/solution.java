import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMaxs(nums) - sumSubarrayMins(nums);
    }

    private long sumSubarrayMaxs(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] < nums[i])) {
                int mid = stack.pop();
                long left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                long right = i - mid;
                sum += nums[mid] * left * right;
            }
            stack.push(i);
        }
        return sum;
    }

    private long sumSubarrayMins(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] > nums[i])) {
                int mid = stack.pop();
                long left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                long right = i - mid;
                sum += nums[mid] * left * right;
            }
            stack.push(i);
        }
        return sum;
    }
}