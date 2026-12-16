class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();
        int len = words[0].length();
        int size = words.length*len;
        for(int k=0;k<len;k++){
            HashMap<String,Integer>map = new HashMap<>();
            for(String w:words){
                map.put(w,map.getOrDefault(w,0)+1);
            }
            int i=k,j=k;
            while(j+len<=s.length()){
                String ch = s.substring(j,j+len);
                if(map.containsKey(ch)){
                    map.put(ch,map.getOrDefault(ch,0)-1);
                }
                if(j-i+1>size){
                    String c = s.substring(i,i+len);
                    if(map.containsKey(c)){
                        map.put(c,map.getOrDefault(c,0)+1);
                    }
                    i+=len;
                }
                if(j-i+len==size){
                    boolean flag=true;
                    for(int x:map.values()){
                        if(x!=0){
                            flag=false;
                            break;
                        }
                    }
                    if(flag)ans.add(i);
                }
                j+=len;
            }
        }
        return ans;
    }
}