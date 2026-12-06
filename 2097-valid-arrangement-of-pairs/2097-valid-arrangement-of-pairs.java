class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Integer> id=new HashMap<>();
        List<Integer> org=new ArrayList<>();
        for (int[] p:pairs){
            for (int x:p){
                if (!id.containsKey(x)){
                    id.put(x,org.size());
                    org.add(x);
                }
            }    
        }        
        int n=org.size();
        List<Integer>[] adj=new List[n];
        for (int i=0;i<n;i++)adj[i]=new ArrayList<>();
        int[] diff=new int[n]; // out - in
        for (int[] p:pairs) {
            int u=id.get(p[0]),v=id.get(p[1]);
            adj[u].add(v);
            diff[u]++;
            diff[v]--;
        }
        int st=id.get(pairs[0][0]);
        for (int i=0; i<n;i++){
            if (diff[i]==1){ 
                st=i;break; 
            }
        }    
        Deque<Integer> stk=new ArrayDeque<>();
        List<Integer> path=new ArrayList<>();
        stk.push(st);
        while (!stk.isEmpty()){
            int u=stk.peek();
            if (!adj[u].isEmpty()){
                stk.push(adj[u].remove(adj[u].size()-1));
            } else {
                path.add(stk.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans=new int[path.size()-1][2];
        for (int i=1;i<path.size();i++){
            ans[i-1][0]=org.get(path.get(i-1));
            ans[i-1][1]=org.get(path.get(i));
        }
        return ans;
    }
}