class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;
        int ans = 10;
        int cur = 9;
        int rem = 9;
        
        for (int i = 2; i <= n && rem > 0; i++) {
            cur *= rem;
            ans += cur;
            rem--;
        }
        return ans;
    }
}