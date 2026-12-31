class Solution {
    public static int findSum(int r, int c, List<List<Integer>> triangle,int[][] dp)  {

    if (r == 0)
        return triangle.get(0).get(0);

    if(dp[r][c] != -1) return dp[r][c];

    int up = Integer.MAX_VALUE;

    if (c < triangle.get(r - 1).size()) {
        up = triangle.get(r).get(c) + findSum(r - 1, c, triangle ,dp);
    }

    int upLeft = Integer.MAX_VALUE;

    if (c > 0) {
        upLeft = triangle.get(r).get(c) + findSum(r - 1, c - 1, triangle,dp);
    }

    return dp[r][c] =  Math.min(up, upLeft);
}

    public int minimumTotal(List<List<Integer>> triangle) {

        int lastRow = triangle.size() - 1;
        int lastCol = triangle.get(lastRow).size() - 1;

        int ans = Integer.MAX_VALUE;

        int[][] dp = new int[triangle.size()][triangle.size()];
        for(int rows[] : dp) Arrays.fill(rows,-1);

        for (int c = 0; c <= lastCol; c++) {
            ans = Math.min(ans, findSum(lastRow, c, triangle,dp));
        }

        return ans;

    }
}