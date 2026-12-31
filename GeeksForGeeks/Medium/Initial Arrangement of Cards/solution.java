class Solution {
    private void add(int[] bit, int idx, int val, int n) {
        for (int i = idx; i <= n; i += i & -i) {
            bit[i] += val;
        }
    }

    // Finds the 1-indexed kth empty slot using binary lifting
    private int findKth(int[] bit, int k, int n) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        for (int step = bitMask; step > 0; step >>= 1) {
            int next = idx + step;
            if (next <= n && bit[next] < k) {
                k -= bit[next];
                idx = next;
            }
        }
        return idx + 1;
    }

    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            add(bit, i, 1, n);
        }

        int[] res = new int[n];
        int pos = 0;
        int rem = n;

        for (int k = 1; k <= n; k++) {
            pos = (pos + k) % rem;
            int idx = findKth(bit, pos + 1, n);
            res[idx - 1] = k;
            add(bit, idx, -1, n);
            rem--;
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int num : res) {
            ans.add(num);
        }
        return ans;
    }
}