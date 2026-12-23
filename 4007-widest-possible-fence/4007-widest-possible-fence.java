class Solution {
    public int maximumWidth(int[] planks) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x:planks){
            freq.put(x,freq.getOrDefault(x,0)+1);
        }
        ArrayList<Integer> list=new ArrayList<>(freq.keySet());
        map.putAll(freq);
        for(int i=0;i<list.size();i++){
            for(int j=i;j<list.size();j++){
                int a=list.get(i);
                int b=list.get(j);
                int count;
                if(a==b){
                    count=freq.get(a)/2;
                }else{
                    count=Math.min(freq.get(a),freq.get(b));
                }
                int sum=a+b;
                map.put(sum,map.getOrDefault(sum,0)+count);
            }
        }
        int ans=0;
        for(int count:map.values()){
            ans=Math.max(ans,count);
        }
        return ans;
    }
}