class Solution {
    public int countSquares(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int totalSquares = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Only compute DP transitions for cells not in the first row/column
                if (matrix[i][j] == 1 && i > 0 && j > 0) {
                    matrix[i][j] = Math.min(matrix[i - 1][j - 1], 
                                   Math.min(matrix[i - 1][j], matrix[i][j - 1])) + 1;
                }
                totalSquares += matrix[i][j];
            }
        }
        return totalSquares;
    }
}
