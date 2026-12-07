
class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {

        int n = nums.length;

        if (n == 0) return new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: Initialize DP and parent arrays
        int[] dp = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);

        int maxLen = 1;
        int lastIndex = 0;

        // Step 3: Build DP
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {

                // Check divisibility
                if (nums[i] % nums[j] == 0) {

                    // Check if we found a better subset
                    if (dp[j] + 1 > dp[i]) {

                        dp[i] = dp[j] + 1;

                        // Store previous index
                        prev[i] = j;
                    }
                }
            }

            // Track global maximum
            if (dp[i] > maxLen) {
                maxLen = dp[i];
                lastIndex = i;
            }
        }

        // Step 4: Reconstruct the subset
        List<Integer> result = new ArrayList<>();

        int curr = lastIndex;

        while (curr != -1) {
            result.add(nums[curr]);
            curr = prev[curr];
        }

        // Reverse because we reconstructed backwards
        Collections.reverse(result);

        return result;
    }
}
