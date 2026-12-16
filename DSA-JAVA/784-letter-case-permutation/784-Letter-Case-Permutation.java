class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> l=new ArrayList<>();
        char[] arr=s.toCharArray();
        hi(arr,0,l);
        return l;
    }
    public void hi(char[] arr2,int index,List<String> d){
        if(index==arr2.length){d.add(new String(arr2));return;} 
        char ch=arr2[index];
        if(Character.isDigit(ch)){
            hi(arr2,index+1,d);
            return ;
        }
        for(int i=0;i<2;i++){
        if(Character.isLetter(ch)){
            if(i==0){
                arr2[index]=ch;
            }
            else{
                arr2[index]=Character.isUpperCase(ch)?Character.toLowerCase(ch):Character.toUpperCase(ch);


            }
            hi(arr2,index+1,d);
            arr2[index]=ch;}
        }
    }
}