class Solution {
    class Pair{
        int quality;
        double ratio;
        Pair(int quality,double ratio){
            this.quality=quality;
            this.ratio=ratio;
        }
    }
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Pair[] worker = new Pair[n];
        for(int i=0;i<n;i++){
            worker[i]=new Pair(
                quality[i],(double)wage[i]/quality[i]
            );
        }
        Arrays.sort(worker,(a,b)->Double.compare(a.ratio,b.ratio));
        PriorityQueue<Integer>pq = new PriorityQueue<>(Collections.reverseOrder());
        int sum=0;
        double ans = Double.MAX_VALUE;
        for(Pair p : worker){
            pq.add(p.quality);
            sum+=p.quality;
            if(pq.size()>k){
                sum-=pq.poll();
            }
            if(pq.size()==k){
                ans=Math.min(ans,sum*p.ratio);
            }
        }
        return ans;
    }
}