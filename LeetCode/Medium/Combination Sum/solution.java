class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, 0, target, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int[] candidates, int i, int target, List<Integer> temp, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (i == candidates.length || target < 0) {
            return;
        }

        // Include candidates
        temp.add(candidates[i]);
        solve(candidates, i, target - candidates[i], temp, ans);
        temp.remove(temp.size() - 1);

        // Exclude candidates and move to the next index
        solve(candidates, i + 1, target, temp, ans);
    }
}