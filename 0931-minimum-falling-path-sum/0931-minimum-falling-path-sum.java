class Solution {

    // private static int minSum(int r, int c, int[][] matrix, int[][] dp) {

    //     if (c < 0 || c > matrix[0].length - 1)
    //         return Integer.MAX_VALUE;

    //     if (r == 0) {
    //         return matrix[0][c];
    //     }

    //     if (dp[r][c] != Integer.MIN_VALUE)
    //         return dp[r][c];

    //     int up = matrix[r][c] + minSum(r - 1, c, matrix, dp);

    //     int leftDiagonal = Integer.MAX_VALUE;
    //     if (c > 0) {
    //         leftDiagonal = matrix[r][c] + minSum(r - 1, c - 1, matrix, dp);
    //     }

    //     int rightDiagonal = Integer.MAX_VALUE;
    //     if (c < matrix[0].length - 1) {
    //         rightDiagonal = matrix[r][c] + minSum(r - 1, c + 1, matrix, dp);
    //     }

    //     return dp[r][c] = Math.min(up, Math.min(leftDiagonal, rightDiagonal));

    // }

    // public int minFallingPathSum(int[][] matrix) {
    //     int n = matrix.length;

    //     int dp[][] = new int[n][n];
    //     int min = Integer.MAX_VALUE;
    //     int sum = 0;
    //     for (int rows[] : dp) {
    //         Arrays.fill(rows, Integer.MIN_VALUE);
    //     }

    //     for (int i = 0; i < n; i++) {
    //         sum = minSum(n - 1, i, matrix, dp);
    //         min = Math.min(min, sum);
    //     }

    //     return min;
    // }

// tabulation solution....
    // public int minFallingPathSum(int[][] matrix) {
    //     int n = matrix.length;
    //     int m = matrix[0].length;

    //     int ans = Integer.MAX_VALUE;

    //     int[][] dp = new int[n][m];

    //     for (int i = 0; i < n; i++) {
    //         for (int j = 0; j < m; j++) {
    //             if (i == 0)
    //                 dp[i][j] = matrix[i][j];

    //             else {
    //                 int up = Integer.MAX_VALUE;
    //                 int left = Integer.MAX_VALUE;
    //                 int right = Integer.MAX_VALUE;
    //                 if (i > 0)
    //                     up = dp[i - 1][j];

    //                 if (j > 0)
    //                     left = dp[i - 1][j - 1];
    //                 if (j < m - 1)
    //                     right = dp[i - 1][j + 1];

    //                 dp[i][j] = Math.min(up, Math.min(left, right)) + matrix[i][j];
    //             }
    //         }
    //     }
    //     for (int j = 0; j < m; j++) {
    //         ans = Math.min(ans, dp[n - 1][j]);
    //     }
    //     return ans;
    // }




//space optimization.....
     public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;

        int ans = Integer.MAX_VALUE;
        int prev[]  = new int[m];

        Arrays.fill(prev,0);

        int[][] dp = new int[n][m];

        for (int i = 0; i < n; i++) {
            int curr[] = new int[m];

            for (int j = 0; j < m; j++) {
                if (i == 0)
                    curr[j] = matrix[i][j];

                else {
                    int up = Integer.MAX_VALUE;
                    int left = Integer.MAX_VALUE;
                    int right = Integer.MAX_VALUE;
                    if (i > 0)
                        up = prev[j];

                    if (j > 0)
                        left = prev[j-1];
                    if (j < m - 1)
                        right = prev[j+1];

                    curr[j] = Math.min(up, Math.min(left, right)) + matrix[i][j];
                }
            }
            prev = curr;
        }
        for (int j = 0; j < m; j++) {
            ans = Math.min(ans,prev[j]);
        }
        return ans;
    }
}