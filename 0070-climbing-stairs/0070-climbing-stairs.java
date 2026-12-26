// this is the solution using memoization....


// class Solution {
//     private static int climb(int n, int[] dp){
//         if(n<=1) return 1;
//         if(dp[n] != -1) return dp[n];
//         return dp[n] = climb(n-1,dp)+climb(n-2,dp);
//     }

//     public int climbStairs(int n) { 
//       int[] dp = new int[n+1];
//       Arrays.fill(dp, -1);
//       return climb(n,dp);   
//     }
// }


class Solution {
    public int climbStairs(int n) { 
        if(n == 0 || n ==1) return 1;
      int[] dp = new int[n+1];
      Arrays.fill(dp, -1);
      int prev2 = 1;
      int prev = 1;
      int curri = 0;

      for(int i=2 ; i <= n ;i++){
        curri = prev2 + prev;
        prev2 = prev;
        prev = curri;
      }

      return curri;  
    }
}