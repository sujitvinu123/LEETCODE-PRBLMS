class Solution {
    List<String> l;
    public List<String> restoreIpAddresses(String s) {
        l=new ArrayList<>();
        hi(s,0,new ArrayList<>());
        return l;
    }
    public void hi(String sv,int index,List<String> s1){
        if(s1.size()==4){
            if(index==sv.length())l.add(String.join(".",s1));
            return ;
        }
        for(int i=index;i<Math.min(index+3,sv.length());i++){
            String p=sv.substring(index,i+1);
            if(p.length()>1 && p.charAt(0)=='0')break;
            if(Integer.parseInt(p)>255)break;
            s1.add(p);
            hi(sv,i+1,s1);
            s1.remove(s1.size()-1);
        }
    }
}