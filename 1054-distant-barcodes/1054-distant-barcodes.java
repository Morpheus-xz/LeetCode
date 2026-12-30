class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int ele:barcodes){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
        ArrayList<Integer> ans = new ArrayList<>();
        pq.addAll(map.keySet());
        while(pq.size()>=2){
            int a = pq.poll();
            int b = pq.poll();
            ans.add(a);
            ans.add(b);
            map.put(a,map.get(a)-1);
            map.put(b,map.get(b)-1);
            if(map.get(a)>0)pq.add(a);
            if(map.get(b)>0)pq.add(b);
        }
        if(!pq.isEmpty())ans.add(pq.poll());
        int[] arr = new int[barcodes.length];
        for(int i=0;i<barcodes.length;i++){
            arr[i]=ans.get(i);
        }
        return arr;
    }
}