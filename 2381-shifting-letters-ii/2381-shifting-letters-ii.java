class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n=s.length();
        int[] diff=new int[n+1];
        for(int i=0;i<shifts.length;i++){
            int l=shifts[i][0];
            int r=shifts[i][1];
            int k=shifts[i][2]==1 ? 1 : -1;
            diff[l]+=k;
            diff[r+1]-=k;
        }
        StringBuilder sb=new StringBuilder();
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=diff[i];
            int pos=((s.charAt(i)-'a'+sum)%26+26)%26;
            char ch=(char)('a'+pos);
            sb.append(ch);
        }
        return sb.toString();
    }
}