class Solution {
    public String reorganizeString(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
            if(map.get(ch)>(s.length()+1)/2)return "";
        }
        PriorityQueue<Character> pq = new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
        StringBuilder ans = new StringBuilder();
        pq.addAll(map.keySet());
        while(pq.size()>=2){
            char a = pq.poll();
            char b = pq.poll();
            ans.append(a);
            ans.append(b);
            map.put(a,map.get(a)-1);
            map.put(b,map.get(b)-1);
            if(map.get(a)>0)pq.add(a);
            if(map.get(b)>0)pq.add(b);
        }
        if(!pq.isEmpty())ans.append(pq.poll());
        return ans.toString();
    }
}