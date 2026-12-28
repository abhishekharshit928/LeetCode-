// class Solution {
    // public int rob(int[] nums) {
    //      int n = nums.length;
    //      if(n==1) return nums[0];
    //     int [] dp = new int[n];
    //     dp[0] = nums[0];
    //     dp[1] = Math.max(nums[0], nums[1]);

    //     for(int i = 2 ; i < n  ;i++){

    //     int left = nums[i] + dp[i-2];
    //     int right = dp[i-1];

    //      dp[i] =  Math.max(left, right);

    //     }
       
    //     return dp[n-1];
        
    // }


   class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if(n == 1) return nums[0];

        int prev2 = nums[0];
        int prev = Math.max(nums[0], nums[1]);

        for(int i = 2; i < n; i++) {

            int left = nums[i] + prev2;
            int right = prev;

            int curr = Math.max(left, right);

            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}
