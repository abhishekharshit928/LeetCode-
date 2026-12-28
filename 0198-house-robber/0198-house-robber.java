class Solution {
    private static int calMoney(int n , int [] nums,int[] dp){
        if(n < 0) return 0;

        int left = nums[n] + calMoney(n-2,nums , dp);
        int right = calMoney(n-1, nums,dp);

        return dp[n] =  Math.max(left, right);
    }
    public int rob(int[] nums) {
         int n = nums.length;
         if(n==1) return nums[0];
        int [] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for(int i = 2 ; i < n  ;i++){

        int left = nums[i] + dp[i-2];
        int right = dp[i-1];

         dp[i] =  Math.max(left, right);

        }
       
        return dp[n-1];
        
    }
}