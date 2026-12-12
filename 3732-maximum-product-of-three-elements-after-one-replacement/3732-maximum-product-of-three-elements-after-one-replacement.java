class Solution {
    public long maxProduct(int[] nums) {
        long max=0;
        long smax=0;
        for(int ele:nums){
            int x = Math.abs(ele);
            if(x>=max){
                smax=max;
                max=x;
            }
            else if(x>smax){
                smax=x;
            }
        }
        return max*smax*100000L;
    }
}