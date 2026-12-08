class Solution {
    public int matrixScore(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        // Step 1: Make first column all 1
        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 0) {
                for (int j = 0; j < n; j++) {
                    grid[i][j] ^= 1;
                }
            }
        }

        int sum = 0;

        // Step 2: Calculate maximum score column-wise
        for (int j = 0; j < n; j++) {
            int ones = 0;

            for (int i = 0; i < m; i++) {
                if (grid[i][j] == 1) {
                    ones++;
                }
            }

            // Choose maximum between ones and zeros
            int maxOnes = Math.max(ones, m - ones);

            sum += maxOnes * (1 << (n - 1 - j));
        }

        return sum;
    }
}