class Solution {
    Boolean[][] dp;
    public boolean canCross(int[] stones) {
        int n = stones.length;
        dp=new Boolean[n][n+1];
        return solve(stones,0,0);
    }
    public boolean solve(int[] stones,int index,int jump){
        if(index==stones.length-1)return true;
        if(dp[index][jump]!=null)return dp[index][jump];
        int[] jumps = {jump-1,jump,jump+1};
        for(int j:jumps){
            int next=stones[index]+j;
            if(j<=0)continue;
            for(int i=index+1;i<stones.length;i++){
                if(stones[i]==next){
                    if(solve(stones,i,j))return dp[i][j]=true;
                }
            }
        }
        return dp[index][jump]=false;
    }
}