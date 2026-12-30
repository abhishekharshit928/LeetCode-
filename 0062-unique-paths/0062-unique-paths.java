class Solution {
    private static int findUnique(int r , int c , int m , int n,int dp[][]){

        

        if(r == 0 || c == 0) return 1;

        if(dp[r][c] != -1) return dp[r][c];

        int right = findUnique(r-1,c,m,n,dp);
        int down = findUnique(r, c-1 , m,n,dp);

        return dp[r][c] = right+down;
    }

    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];
        for(int rows[] : dp) Arrays.fill(rows,-1);
        return findUnique(m-1,n-1,m,n,dp);
    }
}

// class Solution {
//     // private static int findUnique(int r , int c , int m , int n,int dp[][]){

//     //     if(dp[r][c] != -1) return dp[r][c];

//     //     if(r >= m || c >= n) return 1;

//     //     int right = findUnique(r,c+1,m,n);
//     //     int down = findUnique(r+1 , c , m,n);

//     //     return dp[r][c] = right+down;
//     // }

//     public int uniquePaths(int m, int n) {
//         int dp[][] = new int[m][n];
//         // for(int rows[] : dp) Arrays.fill(rows,-1);

//         for(int i = 0 ; i < m ; i++){
//             for(int j = 0 ; j < n ; j++){

//                 if(i < m-1 || j < n-1){

//                     int right = dp[i][j+1];

//                     int left =  dp[i+1][j];

//                     dp[i][j] = right + left;

//                 }
                
//             }
//         }

//         return dp[m-1][n-1];
//     }
// }