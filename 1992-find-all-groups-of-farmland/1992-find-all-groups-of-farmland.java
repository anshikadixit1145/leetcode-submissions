import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Skip forested land
                if (land[i][j] == 0) {
                    continue;
                }

                // Skip if this cell is not the top-left corner of a rectangle
                if ((i > 0 && land[i - 1][j] == 1) || (j > 0 && land[i][j - 1] == 1)) {
                    continue;
                }

                // Find the bottom-most row and right-most column of this rectangle
                int r = i;
                int c = j;
                while (r + 1 < m && land[r + 1][j] == 1) {
                    r++;
                }
                while (c + 1 < n && land[i][c + 1] == 1) {
                    c++;
                }

                result.add(new int[]{i, j, r, c});
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
