class Solution {
    public int longestSubsequence(int[] nums) {
        int xor=0;
        boolean flag=false;
        for(int ele:nums){
            xor^=ele;
            if(ele!=0)flag=true;
        }
        if(xor!=0)return nums.length;
        if(flag) return nums.length-1;
        return 0;
    }
}