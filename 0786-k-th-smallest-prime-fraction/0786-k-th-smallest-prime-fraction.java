class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b)->Double.compare(
                (double)arr[a[0]]/arr[a[1]],
                (double)arr[b[0]]/arr[b[1]]
            )
        );
        for(int j=1;j<n;j++){
            pq.add(new int[]{0,j});
        }
        while(k>1){
            int[] p = pq.poll();
            int a=p[0];
            int b=p[1];
            if(a+1<b){
                pq.add(new int[]{a+1,b});
            }
            k--;
        }
        int[] p = pq.poll();
        return new int[]{arr[p[0]],arr[p[1]]};
    }
}