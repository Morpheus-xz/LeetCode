class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        boolean []isPrime=new boolean[n+1];
        Arrays.fill(isPrime,true);
        for(int k=2;k*k<=n;k++){
            if(isPrime[k]){
                for(int i=k*k;i<=n;i+=k){
                    isPrime[i]=false;
                }
            }
        }
        ArrayList<Integer> primes=new ArrayList<>();
        for(int i=2;i<=n;i++){
            if(isPrime[i])primes.add(i);
        }
        List<Integer> ans = new ArrayList<>();
        int sum = 0;
        for(int i=0; i<primes.size(); i++){
            sum+= primes.get(i);
            if(sum<=s){
                ans.add(primes.get(i));
            }
            else{
                break;
            }
        }
        return ans;
    }
}