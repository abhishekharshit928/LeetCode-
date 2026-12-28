import java.util.Arrays;

class Solution {

    private static int calMoney(int s, int e, int[] nums, int[] dp) {

        if (e < s) return 0;

        if (dp[e] != -1) return dp[e];

        int left = nums[e] + calMoney(s, e - 2, nums, dp);
        int right = calMoney(s, e - 1, nums, dp);

        return dp[e] = Math.max(left, right);
    }

    public int rob(int[] nums) {

        int n = nums.length;

        if (n == 1) return nums[0];

        int[] dp1 = new int[n];
        int[] dp2 = new int[n];

        Arrays.fill(dp1, -1);
        Arrays.fill(dp2, -1);

        int c1 = calMoney(0, n - 2, nums, dp1);
        int c2 = calMoney(1, n - 1, nums, dp2);

        return Math.max(c1, c2);
    }
}