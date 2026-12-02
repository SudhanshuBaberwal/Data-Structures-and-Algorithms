class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n < 3){
            int max = 0;
            for (int num : nums) max = Math.max(max,num);
            return max;
        }
        int [] dp = new int [n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0],nums[1]);
        for (int i=2;i<n-1;i++){
            dp[i] = Math.max(dp[i-1],dp[i-2]+nums[i]);
        }
        int result = dp[n-2];
        dp[1] = nums[1];
        dp[2] = Math.max(nums[1],nums[2]);
        for (int i=3;i<n;i++){
            dp[i] = Math.max(dp[i-1],dp[i-2]+nums[i]);
        }
        return Math.max(result,dp[n-1]);
    }
}