class Solution {

    private static int minSum(int r, int c, int[][] matrix, int[][] dp) {

        if (c < 0 || c > matrix[0].length - 1)
            return Integer.MAX_VALUE;

        if (r == 0) {
            return matrix[0][c];
        }

        if (dp[r][c] != Integer.MIN_VALUE)
            return dp[r][c];

        int up = matrix[r][c] + minSum(r - 1, c, matrix, dp);

        int leftDiagonal = Integer.MAX_VALUE;
        if (c > 0) {
            leftDiagonal = matrix[r][c] + minSum(r - 1, c - 1, matrix, dp);
        }

        int rightDiagonal = Integer.MAX_VALUE;
        if (c < matrix[0].length - 1) {
            rightDiagonal = matrix[r][c] + minSum(r - 1, c + 1, matrix, dp);
        }

        return dp[r][c] = Math.min(up, Math.min(leftDiagonal, rightDiagonal));

    }

    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;

        int dp[][] = new int[n][n];
        int min = Integer.MAX_VALUE;
        int sum = 0;
        for (int rows[] : dp) {
            Arrays.fill(rows, Integer.MIN_VALUE);
        }

        for (int i = 0; i < n; i++) {
            sum = minSum(n - 1, i, matrix, dp);
            min = Math.min(min, sum);
        }

        return min;
    }
}