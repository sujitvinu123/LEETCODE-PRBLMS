class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> l=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:bulbs){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int k:map.keySet()){
            if(map.get(k)%2!=0)l.add(k);
        }
        Collections.sort(l);
        return l;
    }
}