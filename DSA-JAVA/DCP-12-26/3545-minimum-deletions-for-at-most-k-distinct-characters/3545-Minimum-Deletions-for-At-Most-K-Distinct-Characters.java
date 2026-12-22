class Solution {
    public int minDeletion(String s, int k) {
        int count=0;
        HashMap<Integer,Integer> set=new HashMap<>();
        for(int i=0;i<s.length();i++){
            int n=s.charAt(i)-'a';
            set.put(n,set.getOrDefault(n,0)+1);
        }
        int min=0;
        ArrayList<Integer> l=new ArrayList<>(set.values());
        Collections.sort(l);
        int r=set.size()-k;
        if(set.size()<=k)return 0;
        for(int i=0;i<r;i++){
            min+=l.get(i);
        }
        
        return min;

            }
}