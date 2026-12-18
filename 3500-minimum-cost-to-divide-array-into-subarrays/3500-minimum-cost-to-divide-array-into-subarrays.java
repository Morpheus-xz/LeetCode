class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] pre=new long[n+1];
        long[] preCost=new long[n+1];
        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+nums[i];
            preCost[i+1]=preCost[i]+cost[i];
        }
        long[] dp=new long[n+1];
        dp[0]=0;
        for(int i=1;i<=n;i++){
            dp[i]=Long.MAX_VALUE;
            for(int j=0;j<i;j++){
                long currCost=pre[i]*(preCost[i]-preCost[j])+k*(preCost[n]-preCost[j]);
                dp[i]=Math.min(dp[i],dp[j]+currCost);
            }
        }
        return dp[n];
    }
}