class Solution {
   // this is the dp solution of this question .. and memoiaztion also..

    // private static int findUnique(int r, int c, int obstacleGrid[][], int dp[][]) {

    //     if (r < 0 || c < 0) {
    //         return 0;
    //     }

    //     if (obstacleGrid[r][c] == 1) {
    //         return 0;
    //     }

    //     if (r == 0 && c == 0) {
    //         return 1;
    //     }

    //     if (dp[r][c] != -1) {
    //         return dp[r][c];
    //     }

    //     int up = findUnique(r - 1, c, obstacleGrid, dp);
    //     int left = findUnique(r, c - 1, obstacleGrid, dp);

    //     return dp[r][c] = up + left;
    // }

    // public int uniquePathsWithObstacles(int[][] obstacleGrid) {

    //     int m = obstacleGrid.length;
    //     int n = obstacleGrid[0].length;

    //     int dp[][] = new int[m][n];

    //     for (int rows[] : dp) {
    //         Arrays.fill(rows, -1);
    //     }

    //     return findUnique(m - 1, n - 1, obstacleGrid, dp);
    // }

    // this is the tabulation method ..

    // public int uniquePathsWithObstacles(int[][] obstacleGrid) {

    //     int m = obstacleGrid.length;
    //     int n = obstacleGrid[0].length;

    //     int dp[][] = new int[m][n];

    //     for (int rows[] : dp) {
    //         Arrays.fill(rows, -1);
    //     }

    //     for(int i = 0 ; i < m ; i++){
    //         for(int j = 0 ; j < n ; j++){
    //             if(obstacleGrid[i][j] == 1) dp[i][j] = 0;
    //             else{

    //                 if(i == 0 && j == 0 ) dp[i][j] = 1;
    //                 else{
    //                     int right = 0;
    //                 int left = 0;
                
    //                 if(i > 0)  right = dp[i-1][j];
    //                 if(j > 0)  left =  dp[i][j-1];

    //                 dp[i][j] = right + left;
    //                 }

    //             }
    //         }
    //     }
    //     return dp[m-1][n-1];
    // }









        public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        int prev[] = new int[n];

        Arrays.fill(prev , 0);

        for(int i = 0 ; i < m ; i++){
            int [] temp = new int[n];
            for(int j = 0 ; j < n ; j++){
                if(obstacleGrid[i][j] == 1) temp[j] = 0;
                else{

                    if(i == 0 && j == 0 ) temp[j] = 1;
                    else{
                    int right = 0;
                    int left = 0;
                
                    if(i > 0)  right = prev[j];
                    if(j > 0)  left =  temp[j-1];

                    temp[j] = right + left;
                    }

                }
            }
            prev = temp;
        }
        return prev[n-1];
    }
}