class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = Math.min(a,Math.min(b,c));
        long high = n*low;
        long ab=lcm(a,b);
        long bc=lcm(b,c);
        long ca=lcm(c,a);
        long abc=lcm(ab,c);
        while(low<=high){
            long mid = low+(high-low)/2;
            long count = mid/a+mid/b+mid/c;
            count -= mid/ab+mid/bc+mid/ca;
            count+=mid/abc;
            if(count<n){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return (int)low;
    }
    public long gcd(long a,long b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
    public long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
}