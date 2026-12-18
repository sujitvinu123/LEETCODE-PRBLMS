class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
         int[] d=new int[n];
         Arrays.fill(d,100000000);
         d[src]=0;
         for(int i=0;i<=k;i++){
            int[] t=d.clone();
            for(int[] v:flights){
                int e=v[0];
                int f=v[1];
                int g=v[2];
                if(d[e]!=100000000 && d[e]+g<t[f])t[f]=d[e]+g;
            }
            d=t;
         }
         return d[dst]==100000000?-1:d[dst];
    }
}