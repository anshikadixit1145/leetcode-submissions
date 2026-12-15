class Solution {
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int origColor = grid[row][col];

        dfs(grid, visited, row, col, origColor, color);
        return grid;
    }

    private void dfs(int[][] grid, boolean[][] visited, int r, int c, int origColor, int newColor) {
        visited[r][c] = true;
        boolean isBorder = false;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            // Out of bounds means current cell is on the grid border
            if (nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length) {
                isBorder = true;
            } else if (!visited[nr][nc]) {
                if (grid[nr][nc] == origColor) {
                    dfs(grid, visited, nr, nc, origColor, newColor);
                } else {
                    // Adjacent to a different color means current cell is a component border
                    isBorder = true;
                }
            }
        }

        if (isBorder) {
            grid[r][c] = newColor;
        }
    }
}
