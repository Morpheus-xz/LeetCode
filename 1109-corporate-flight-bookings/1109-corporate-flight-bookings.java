class Solution {
    public int[] corpFlightBookings(int[][] b, int n) {
        int[] diff = new int[n];
        for(int i=0;i<b.length;i++){
            int l=b[i][0]-1;
            int r=b[i][1]-1;
            int k=b[i][2];
            diff[l]+=k;
            if(r+1<n)diff[r+1]-=k;
        }
        for(int i=1;i<n;i++){
        diff[i]+=diff[i-1];
    }
    return diff;
    }
}