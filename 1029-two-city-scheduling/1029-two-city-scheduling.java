class Solution {
    public int twoCitySchedCost(int[][] costs) {
        Arrays.sort(costs,(a,b)->Integer.compare(a[0]-a[1],b[0]-b[1]));
        int n=costs.length;
        int ans=0;
        for (int i=0;i<n/2;i++){
            ans+=costs[i][0];
            ans+=costs[i+n/2][1];
        }
        return ans;
    }
}