class Solution {
    public int countPyramids(int[][] grid) {
        return count(reverse(grid)) + count(grid);
    }

    // Counts upright pyramids where dp[i][j] represents the maximum pyramid height with apex (i, j)
    private int count(int[][] dp) {
        int ans = 0;
        int m = dp.length;
        int n = dp[0].length;

        for (int i = m - 2; i >= 0; --i) {
            for (int j = 1; j + 1 < n; ++j) {
                if (dp[i][j] == 1) {
                    dp[i][j] = Math.min(dp[i + 1][j - 1], Math.min(dp[i + 1][j], dp[i + 1][j + 1])) + 1;
                    ans += dp[i][j] - 1;
                }
            }
        }
        return ans;
    }

    // Reverses the rows of the grid so inverse pyramids become upright pyramids
    private int[][] reverse(int[][] grid) {
        int m = grid.length;
        int[][] reversed = new int[m][];
        for (int i = 0; i < m; ++i) {
            reversed[i] = grid[m - 1 - i].clone();
        }
        return reversed;
    }
}
