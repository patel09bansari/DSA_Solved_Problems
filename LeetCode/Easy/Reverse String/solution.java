class Solution {
    public void reverseString(char[] s) {
        helper(s, 0, s.length - 1);
    }

    private void helper(char[] s, int i, int j) {
        if (i >= j) {
            return;
        }
        char temp = s[i];
        s[i] = s[j];
        s[j] = temp;
        helper(s, i + 1, j - 1);
    }
}
        // int left = 0;
        // int right = s.length - 1;

        // //Base case
        // while(left < right){
        //     // case 1 
        //     char temp = s[left];
        //     s[left] = s[right];
        //     s[right] = temp;

        //     left++;
        //     right--;
        // }
