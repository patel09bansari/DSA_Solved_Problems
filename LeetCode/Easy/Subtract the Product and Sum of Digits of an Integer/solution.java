class Solution {
    private int productDigits(int n) {
        if (n == 0) {
            return 1;
        }
        return (n % 10) * productDigits(n / 10);
    }

    private int sumDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumDigits(n / 10);
    }

    public int subtractProductAndSum(int n) {
        return productDigits(n) - sumDigits(n);
    }
}