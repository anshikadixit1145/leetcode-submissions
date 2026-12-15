import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        Map<Integer, Integer> areaMap = new HashMap<>();
        int islandId = 2; // Start IDs at 2 since 0 and 1 are already in the grid
        int maxArea = 0;

        // Step 1: Label each island and record its area
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int area = dfs(grid, i, j, islandId);
                    areaMap.put(islandId, area);
                    maxArea = Math.max(maxArea, area);
                    islandId++;
                }
            }
        }

        // Step 2: Check every 0 to see how much area it can connect
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    Set<Integer> seenIds = new HashSet<>();
                    int connectedArea = 1;

                    for (int[] d : dirs) {
                        int ni = i + d[0];
                        int nj = j + d[1];
                        if (ni >= 0 && nj >= 0 && ni < n && nj < n && grid[ni][nj] > 1) {
                            int id = grid[ni][nj];
                            if (seenIds.add(id)) {
                                connectedArea += areaMap.get(id);
                            }
                        }
                    }
                    maxArea = Math.max(maxArea, connectedArea);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int r, int c, int id) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != 1) {
            return 0;
        }
        grid[r][c] = id;
        return 1 + dfs(grid, r + 1, c, id)
                 + dfs(grid, r - 1, c, id)
                 + dfs(grid, r, c + 1, id)
                 + dfs(grid, r, c - 1, id);
    }
}
