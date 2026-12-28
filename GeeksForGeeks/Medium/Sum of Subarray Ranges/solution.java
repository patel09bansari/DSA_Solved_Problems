import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        return (int) (sumSubarrayMax(arr) - sumSubarrayMin(arr));
    }

    private long sumSubarrayMax(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] <= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sum += arr[mid] * count;
            }
            stack.push(i);
        }
        return sum;
    }

    private long sumSubarrayMin(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                long count = (long) (mid - left) * (i - mid);
                sum += arr[mid] * count;
            }
            stack.push(i);
        }
        return sum;
    }
}