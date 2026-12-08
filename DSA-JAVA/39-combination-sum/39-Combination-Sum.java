class Solution {
    List<List<Integer>> l;
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        l=new ArrayList<>();
        hi(candidates,target,0,new ArrayList<>());
        return l;
    }
    public void hi(int[] c, int t,int index,List<Integer> temp){
        if(t==0){l.add(new ArrayList<>(temp));return ;}
        if(t<0)return ;
        for(int i=index;i<c.length;i++){
            temp.add(c[i]);
            hi(c,t-c[i],i,temp);
            temp.remove(temp.size()-1);
        }
        
    }
}