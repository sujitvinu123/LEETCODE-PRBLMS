class Solution {
    String[] s={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        
        List<String> l=new ArrayList<>();
        hi(digits,0,"",l);
        return l;
    }
    public void hi(String sv,int index, String c, List<String> r){
        int digit=sv.length();
        if(index==digit){r.add(c);return ;}
        String le=s[sv.charAt(index)-'0'];
        for(int i=0;i<le.length();i++){
           char ch=le.charAt(i);
           hi(sv,index+1,c+ch,r);
        }
    }
}