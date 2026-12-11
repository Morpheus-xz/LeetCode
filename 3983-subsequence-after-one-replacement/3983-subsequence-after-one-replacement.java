class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = t.length();
        int m = s.length();
        int i=0,j=0,k=0;
        while(j<n){
            if(s.charAt(k)==t.charAt(j)){
                k++;
            }
            else if(k==i)k++;
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            if(k==m)return true;
            j++;
        }
        return false;
    }
}