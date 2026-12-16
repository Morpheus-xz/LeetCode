class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>ans = new ArrayList<>();
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch:p.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int i=0,j=0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
            }
            if(j-i+1>p.length()){
                char c = s.charAt(i);
                if(map.containsKey(c)){
                    map.put(c,map.getOrDefault(c,0)+1);
                }
                i++;
            }
            if(j-i+1==p.length()){
                boolean v = true;
                for(int x:map.values()){
                    if(x!=0){
                        v=false;
                        break;
                    }
                }
                if(v)ans.add(i);
            }
            j++;
        }
        return ans;
    }
}