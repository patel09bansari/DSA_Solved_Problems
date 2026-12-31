class Solution {
    //string arr
    String[] keypad = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        //res list
        List<String> res = new ArrayList<>();

        //BC
        if (digits == null || digits.isEmpty()) {
            return res;
        }
        //RC
        solve(digits, 0, "", res);
        return res;
    } // <-- added this brace to close letterCombinations

    //RF
    private void solve(String digits, int index, String current, List<String> res) {
        if (index == digits.length()) {
            res.add(current);
            return;
        }
        // <-- removed the extra closing brace that was here

        String letters = keypad[digits.charAt(index) - '0'];

        for (int i = 0; i < letters.length(); i++) {
            solve(digits, index + 1, current + letters.charAt(i), res);
        }
    }
}