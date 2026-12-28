class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1001];
        for(int i=0;i<trips.length;i++){
            int k=trips[i][0];
            int l=trips[i][1];
            int r=trips[i][2];
            diff[l]+=k;
            diff[r]-=k;
        }
        int sum=0;
        for(int i=0;i<diff.length;i++){
            sum+=diff[i];
            if(sum>capacity){
                return false;
            }
        }
        return true;
    }
}