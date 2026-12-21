class Solution {
    int[][][] dp;
    public boolean possiblyEquals(String s1,String s2){
        dp=new int[s1.length()+1][s2.length()+1][1999];
        return dfs(s1,s2,0,0,0);
    }
    public boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n=s1.length();
        int m=s2.length();
        if (i==n && j==m){
            return diff==0;
        }
        if (dp[i][j][diff+999]!=0){
            return dp[i][j][diff+999]==1;
        }
        if (diff<=0){
            int num=0;
            for (int k=i;k<n&& Character.isDigit(s1.charAt(k));k++) {
                num=num*10+(s1.charAt(k)-'0');
                if (dfs(s1,s2,k+1,j,diff+num)){
                    dp[i][j][diff+999]=1;
                    return true;
                }
            }
        }
        if (diff>=0){
            int num=0;
            for (int k=j;k<m && Character.isDigit(s2.charAt(k));k++){
                num=num*10+(s2.charAt(k)-'0');
                if (dfs(s1,s2,i,k+1,diff-num)){
                    dp[i][j][diff+999]=1;
                    return true;
                }
            }
        }
        if (diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                dp[i][j][diff + 999] = 1;
                return true;
            }
        }
        if (diff>0 && j<m && Character.isLetter(s2.charAt(j))){
            if (dfs(s1,s2,i,j+1,diff-1)){
                dp[i][j][diff+999]=1;
                return true;
            }
        }
        if (diff==0 && i<n && j <m
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                dp[i][j][diff + 999] = 1;
                return true;
            }
        }
        dp[i][j][diff + 999] = -1;
        return false;
    }
}