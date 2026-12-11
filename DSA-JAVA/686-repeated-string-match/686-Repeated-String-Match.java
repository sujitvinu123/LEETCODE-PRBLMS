class Solution {
    public int repeatedStringMatch(String a, String b) {
        int n=a.length();
        int m=b.length();
        int t=(m+n-1)/n;
        int v=(m+n-1)/n;
        int[] lps=new int[m];
        int len=0;
        int i=1;
        while(i<m ){
            if(b.charAt(len)==b.charAt(i)){len++;lps[i]=len;i++;}
            else{
                if(len!=0){
                    len=lps[len-1];
                }
                else{
                    lps[i]=0;
                    i++;
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(t>0){
            sb.append(a);
            t--;
        }
        int count=v;
        while(count<=v+1){
        int ap=0;
        int bp=0;
        int size=0;
        while(ap<sb.length()){
            if(sb.charAt(ap)==b.charAt(bp)){ap++;bp++;}
            if(bp==m){return count;}
            else if(ap < sb.length() && sb.charAt(ap) != b.charAt(bp)){
                if(bp!=0){
                    bp=lps[bp-1];
                }
                else{
                    ap++;
                }
            }
            

        }
        sb.append(a);
        count++;
        
    }
    return -1;
}
}