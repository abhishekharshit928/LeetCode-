class Solution {
    private static int findUnique(int r , int c , int m , int n,int dp[][]){

        if(dp[r][c] != -1) return dp[r][c];

        if(r >= m || c >= n) return 1;

        int right = findUnique(r,c+1,m,n,dp);
        int down = findUnique(r+1 , c , m,n,dp);

        return dp[r][c] = right+down;
    }

    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];
        for(int rows[] : dp) Arrays.fill(rows,-1);
        return findUnique(0,0,m-1,n-1,dp);
    }
}