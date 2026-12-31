// class Solution {
//     public static int findSum(int r, int c, List<List<Integer>> triangle,int[][] dp)  {

//     if (r == 0)
//         return triangle.get(0).get(0);

//     if(dp[r][c] != -1) return dp[r][c];

//     int up = Integer.MAX_VALUE;

//     if (c < triangle.get(r - 1).size()) {
//         up = triangle.get(r).get(c) + findSum(r - 1, c, triangle ,dp);
//     }

//     int upLeft = Integer.MAX_VALUE;

//     if (c > 0) {
//         upLeft = triangle.get(r).get(c) + findSum(r - 1, c - 1, triangle,dp);
//     }

//     return dp[r][c] =  Math.min(up, upLeft);
// }

//     public int minimumTotal(List<List<Integer>> triangle) {

//         int lastRow = triangle.size() - 1;
//         int lastCol = triangle.get(lastRow).size() - 1;

//         int ans = Integer.MAX_VALUE;

//         int[][] dp = new int[triangle.size()][triangle.size()];
//         for(int rows[] : dp) Arrays.fill(rows,-1);

//         for (int c = 0; c <= lastCol; c++) {
//             ans = Math.min(ans, findSum(lastRow, c, triangle,dp));
//         }

//         return ans;

//     }
// }




class Solution {
//     public static int findSum(int r, int c, List<List<Integer>> triangle,int[][] dp)  {

//     if (r == 0)
//         return triangle.get(0).get(0);

//     if(dp[r][c] != -1) return dp[r][c];

//     int up = Integer.MAX_VALUE;

//     if (c < triangle.get(r - 1).size()) {
//         up = triangle.get(r).get(c) + findSum(r - 1, c, triangle ,dp);
//     }

//     int upLeft = Integer.MAX_VALUE;

//     if (c > 0) {
//         upLeft = triangle.get(r).get(c) + findSum(r - 1, c - 1, triangle,dp);
//     }

//     return dp[r][c] =  Math.min(up, upLeft);
// }


// this is the tabulation method..

    // public int minimumTotal(List<List<Integer>> triangle) {

    //     int lastRow = triangle.size() - 1;
    //     int lastCol = triangle.get(lastRow).size() - 1;

    //     int ans = Integer.MAX_VALUE;

    //     int[][] dp = new int[triangle.size()][triangle.size()];
    //     for(int rows[] : dp) Arrays.fill(rows,-1);

    //     for(int i = 0 ; i < triangle.size() ; i++ ){
    //         for(int j=0 ; j < triangle.get(i).size() ; j++){
    //             if (i == 0) dp[i][j] = triangle.get(0).get(0);
    //             else{
    //                 int up = Integer.MAX_VALUE;
    //                 int left = Integer.MAX_VALUE;
    //                 if (j < triangle.get(i - 1).size()) up = dp[i-1][j];
    //                 if(j > 0) left = dp[i-1][j-1];

    //                 dp[i][j] = Math.min(up , left) + triangle.get(i).get(j);
    //             }
    //         }
    //     }

    //     for(int i = 0 ; i < triangle.size() ; i++){
    //         ans  = Math.min(ans,dp[lastRow][i]);
    //     }

    //     return ans;

    // }
    
// space optimization method........

    public int minimumTotal(List<List<Integer>> triangle) {

        int lastRow = triangle.size() - 1;
        int lastCol = triangle.get(lastRow).size() - 1;

        int ans = Integer.MAX_VALUE;

        int[] prev = new int[triangle.size()];
         Arrays.fill(prev,0);

        for(int i = 0 ; i < triangle.size() ; i++ ){
            int curr[] = new int[triangle.size()];
            for(int j=0 ; j < triangle.get(i).size() ; j++){
                if (i == 0) curr[j] = triangle.get(0).get(0);
                else{
                    int up = Integer.MAX_VALUE;
                    int left = Integer.MAX_VALUE;
                    if (j < triangle.get(i - 1).size()) up = prev[j];
                    if(j > 0) left = prev[j-1];

                    curr[j] = Math.min(up , left) + triangle.get(i).get(j);
                }
            }
            prev = curr;
        }

        for(int i = 0 ; i < triangle.size() ; i++){
            ans  = Math.min(ans , prev[i]);
        }

        return ans;

    }

   
}