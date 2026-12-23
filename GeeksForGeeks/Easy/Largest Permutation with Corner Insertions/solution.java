import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> dq = new ArrayDeque<>();

        for (int num : arr) {
            if (dq.isEmpty() || num >= dq.peekFirst()) {
                dq.addFirst(num);
            } else {
                dq.addLast(num);
            }
        }

        return new ArrayList<>(dq);
    }
}