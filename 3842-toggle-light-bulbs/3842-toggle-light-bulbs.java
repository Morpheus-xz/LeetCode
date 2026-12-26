class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new TreeSet<>();
        for(int ele:bulbs){
            if(set.contains(ele))set.remove(ele);
            else set.add(ele);
        }
        return new ArrayList<>(set);
    }
}