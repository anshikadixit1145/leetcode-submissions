class Solution {
    private Boolean[][][] dp;

    public boolean possiblyEquals(String a, String b) {
        int n = a.length(), m = b.length();
        dp = new Boolean[n + 1][m + 1][2000];
        return solve(0, 0, 0, a, b);
    }

    private boolean solve(int x, int y, int offset, String a, String b) {
        int n = a.length(), m = b.length();
        if (x == n && y == m) return offset == 0;
        if (dp[x][y][offset + 1000] != null) return dp[x][y][offset + 1000];

        if (x < n && Character.isDigit(a.charAt(x))) {
            int val = 0;
            for (int k = x; k < n && Character.isDigit(a.charAt(k)); k++) {
                val = val * 10 + (a.charAt(k) - '0');
                if (solve(k + 1, y, offset + val, a, b)) return dp[x][y][offset + 1000] = true;
            }
            return dp[x][y][offset + 1000] = false;
        }

        if (y < m && Character.isDigit(b.charAt(y))) {
            int val = 0;
            for (int k = y; k < m && Character.isDigit(b.charAt(k)); k++) {
                val = val * 10 + (b.charAt(k) - '0');
                if (solve(x, k + 1, offset - val, a, b)) return dp[x][y][offset + 1000] = true;
            }
            return dp[x][y][offset + 1000] = false;
        }

        if (offset > 0) {
            return dp[x][y][offset + 1000] = (y < m && solve(x, y + 1, offset - 1, a, b));
        }
        if (offset < 0) {
            return dp[x][y][offset + 1000] = (x < n && solve(x + 1, y, offset + 1, a, b));
        }
        return dp[x][y][offset + 1000] = (x < n && y < m && a.charAt(x) == b.charAt(y) && solve(x + 1, y + 1, 0, a, b));
    }
}
