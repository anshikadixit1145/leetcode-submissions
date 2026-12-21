class Solution {
    private Boolean[][] dp;

    public boolean isMatch(String s, String p) {
        dp = new Boolean[s.length() + 1][p.length() + 1];
        return solve(0, 0, s, p);
    }

    private boolean solve(int i, int j, String s, String p) {
        if (j == p.length()) return i == s.length();
        if (dp[i][j] != null) return dp[i][j];

        boolean ans;
        if (p.charAt(j) == '*') {
            // '*' matches 0 characters (advance p) OR 1+ characters (advance s)
            ans = solve(i, j + 1, s, p) || (i < s.length() && solve(i + 1, j, s, p));
        } else {
            boolean firstMatch = i < s.length() && (p.charAt(j) == '?' || s.charAt(i) == p.charAt(j));
            ans = firstMatch && solve(i + 1, j + 1, s, p);
        }

        return dp[i][j] = ans;
    }
}
