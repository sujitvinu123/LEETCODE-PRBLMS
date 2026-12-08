class Solution {
    List<List<String>> l;
    public List<List<String>> partition(String s) {
        l=new ArrayList<>();
        hi(s,0,new ArrayList<>());
        return l;
    }
    public void hi(String s1,int index,List<String> w){
        if(index==s1.length()){
            l.add(new ArrayList<>(w));
            return ;
        }
        for(int i=index;i<s1.length();i++){
            String o=s1.substring(index,i+1);
            String d=new StringBuilder(o).reverse().toString();
            if(o.equals(d)){
                w.add(o);
            
            hi(s1,i+1,w);
            w.remove(w.size()-1);
            }
        }
    }
}