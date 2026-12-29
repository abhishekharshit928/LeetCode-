// this is the solution using dp and memoization ........
// class Solution {

//     private static int calMoney(int s, int e, int[] nums, int[] dp) {

//         if (e < s) return 0;

//         if (dp[e] != -1) return dp[e];

//         int left = nums[e] + calMoney(s, e - 2, nums, dp);
//         int right = calMoney(s, e - 1, nums, dp);

//         return dp[e] = Math.max(left, right);
//     }

//     public int rob(int[] nums) {

//         int n = nums.length;

//         if (n == 1) return nums[0];

//         int[] dp1 = new int[n];
//         int[] dp2 = new int[n];

//         Arrays.fill(dp1, -1);
//         Arrays.fill(dp2, -1);

//         int c1 = calMoney(0, n - 2, nums, dp1);
//         int c2 = calMoney(1, n - 1, nums, dp2);

//         return Math.max(c1, c2);
//     }
// }


// solution using tabulation and space optimization.........
class Solution {

    private static int calMoney(int s, int e, int[] nums) {

        int [] dp = new int[nums.length];
        dp[s] = nums[s];

        for(int i = s+1 ; i <= e ; i++){

            int left = nums[i];

            if(i > s+1) left += dp[i-2];

            int right  = dp[i-1];

            dp[i] = Math.max(left , right);

        }

        return dp[e];
    }

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1) return nums[0];

        int c1 = calMoney(0, n - 2, nums);
        int c2 = calMoney(1, n - 1, nums);

        return Math.max(c1, c2);
    }
}