// Last updated: 9/12/2026, 3:58:28 am
class Solution {
    String[][] dp; // CHANGED: memo by range (i, j)

    public String longestPalindrome(String s) {
        dp = new String[s.length()][s.length()];
        return solve(0, s.length() - 1, s); // CHANGED: main just starts the recursion
    }

    // longest palindrome inside s[i..j]
    private String solve(int i, int j, String s) {
        if (i > j) return "";                              // empty range
        if (dp[i][j] != null) return dp[i][j];             // already computed

        if (isPal(s, i, j)) {                              // whole range is palindrome → best possible
            return dp[i][j] = s.substring(i, j + 1);
        }

        String left  = solve(i + 1, j, s);                 // drop first char
        String right = solve(i, j - 1, s);                 // drop last char

        return dp[i][j] = (left.length() >= right.length()) ? left : right;
    }

    private boolean isPal(String s, int i, int j) {        // CHANGED: check by indexes, no reverse copy
        while (i < j) {
            if (s.charAt(i++) != s.charAt(j--)) return false;
        }
        return true;
    }
}