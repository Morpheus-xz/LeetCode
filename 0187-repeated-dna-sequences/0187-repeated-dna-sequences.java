class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> ans = new HashSet<>();
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<=s.length()-10;i++){
            String str = s.substring(i,i+10);
            map.put(str,map.getOrDefault(str,0)+1);
            if(map.get(str)>1)ans.add(str);
        }
        return new ArrayList<>(ans);
    }
}