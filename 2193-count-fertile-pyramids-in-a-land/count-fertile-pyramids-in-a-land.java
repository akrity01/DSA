
class Solution {

    public int countPyramids(int[][] grid) {

        int upright = count(grid, true);
        int inverted = count(grid, false);

        return upright + inverted;
    }

    public int count(int[][] grid, boolean isUpright) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        // Upright: bottom to top
        // Inverted: top to bottom

        for (int r = isUpright ? m - 1 : 0;
             isUpright ? r >= 0 : r < m;
             r += isUpright ? -1 : 1) {

            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    continue;
                }

                int nextRow = isUpright ? r + 1 : r - 1;

                int left = 0;
                int middle = 0;
                int right = 0;

                if (nextRow >= 0 && nextRow < m) {

                    if (c - 1 >= 0) {
                        left = dp[nextRow][c - 1];
                    }

                    middle = dp[nextRow][c];

                    if (c + 1 < n) {
                        right = dp[nextRow][c + 1];
                    }
                }

                dp[r][c] = 1 + Math.min(
                    left,
                    Math.min(middle, right)
                );

                count += dp[r][c] - 1;
            }
        }

        return count;
    }
}
