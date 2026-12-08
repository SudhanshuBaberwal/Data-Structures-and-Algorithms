class Solution {
    public int findLongestChain(int[][] pairs) {
        int n = pairs.length;
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
        int [] dp = new int [n+1];
        Arrays.fill(dp,1);
        int result = 0;
        for (int i=0;i<n;i++){
            for (int j=0;j<i;j++){
                if (pairs[j][1] < pairs[i][0]){
                    dp[i] = Math.max(dp[i],1+dp[j]);
                }
            }
            result = Math.max(result,dp[i]);
        }  
        return result;
    }
}