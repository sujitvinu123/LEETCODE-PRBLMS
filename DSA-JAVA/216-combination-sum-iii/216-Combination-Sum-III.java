class Solution {
    List<List<Integer>> l;
    public List<List<Integer>> combinationSum3(int k, int n) {
        l=new ArrayList<>();
        hi(k,n,1,new ArrayList<>());
        return l;
    }
    public void hi(int te,int target,int index,List<Integer> t){
        if(target==0 && t.size()==te){
            l.add(new ArrayList<>(t));
        }
        if(target<0){
            return ;
        }
        for(int i=index;i<=9;i++){
            t.add(i);
            hi(te,target-i,i+1,t);
            t.remove(t.size()-1);
        }
    }
}