class Solution {
    public int subsequenceSum(String s) {
        // code here
       int n = s.length();
      long MOD = 1000000007L;
      long res = 0;

      // Calculate 2^(n-1) using simple iteration
      long power = 1;

      for (int i = 0; i < n - 1; i++) {
          power = (power * 2) % MOD;
      }

      // Calculate contribution of each digit
      for (int i = 0; i < n; i++) {
          int num = s.charAt(i) - '0';
          res = (res + num * power) % MOD;
      }

      return (int) res;
    }
}