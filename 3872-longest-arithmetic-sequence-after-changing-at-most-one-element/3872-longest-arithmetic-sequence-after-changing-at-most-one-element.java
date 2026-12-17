class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        int m=n-1;
        int diff[]=new int[m];
        for(int i=0;i<m;i++){
            diff[i]=nums[i+1]-nums[i];
        }
        int left[]=new int[m];
        int right[]=new int[m];
        left[0]=1;
        for(int i=1;i<m;i++){
            if(diff[i]==diff[i-1]){
                left[i]=left[i-1]+1;
            }else{
                left[i]=1;
            }
        }
        right[m-1]=1;
        for(int i=m-2;i>=0;i--){
            if(diff[i]==diff[i+1]){
                right[i]=right[i+1]+1;
            }else{
                right[i]=1;
            }
        }
        int ans=0;
        for(int i=0;i<m;i++){
            ans=Math.max(ans,left[i]+2);
        }
        for(int i=1;i<n-1;i++){
            int sum=diff[i-1]+diff[i];
            if(sum%2!=0){
                continue;
            }
            int d=sum/2;
            int len=3;
            if(i-2>=0 && diff[i-2]==d){
                len+=left[i-2];
            }
            if(i+1<m && diff[i+1]==d){
                len+=right[i+1];
            }
            ans=Math.max(ans,len);
        }
        return Math.min(ans,n);
    }
}