class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long result = Long.MAX_VALUE;
        long sum = 0; 
        int ans = -1;
        for (int i = 0; i < n; i++) sum += nums[i];
        long[] prefix = new long[n]; 
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        for (int i = 0; i < n; i++) {
            long first = prefix[i] / (i + 1);
            long second = (i == n - 1) ? 0 : (sum - prefix[i]) / (n - i - 1);
            long s = Math.abs(first - second);
            if (s < result) {
                result = s;
                ans = i;
            }
        }
        return ans;
    }
}