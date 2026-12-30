class Solution {

    private static int findUnique(int r, int c, int obstacleGrid[][], int dp[][]) {

        // Out of bounds
        if (r < 0 || c < 0) {
            return 0;
        }

        // If current cell contains an obstacle
        if (obstacleGrid[r][c] == 1) {
            return 0;
        }

        // Starting point
        if (r == 0 && c == 0) {
            return 1;
        }

        // Already calculated
        if (dp[r][c] != -1) {
            return dp[r][c];
        }

        int up = findUnique(r - 1, c, obstacleGrid, dp);
        int left = findUnique(r, c - 1, obstacleGrid, dp);

        return dp[r][c] = up + left;
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int dp[][] = new int[m][n];

        for (int rows[] : dp) {
            Arrays.fill(rows, -1);
        }

        return findUnique(m - 1, n - 1, obstacleGrid, dp);
    }
}