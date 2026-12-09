class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> l=new ArrayList<>();
        int max=0;
        for(int i=0;i<=n;i++){
            l.add(new ArrayList<>());
        }
        for(int[] t:times){
            int u=t[0];
            int v=t[1];
            int w=t[2];
            l.get(u).add(new int[]{v,w});
        }
        int[] d=new int[n+1];
        Arrays.fill(d,Integer.MAX_VALUE);
        int src=k;
        d[src]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.add(new int[]{0,src});
        while(!pq.isEmpty()){
             int[] c=pq.poll();
             int distance=c[0];
             int node=c[1];
             if(distance>d[node])continue;
             for(int[] m:l.get(node)){
                int neighbour=m[0];
                int adjacent=m[1];
                int newd=distance+adjacent;
                if(newd<d[neighbour]){
                   d[neighbour]=newd;
                   pq.add(new int[]{newd,neighbour});
                }
             }
        }
        for(int i=1;i<=n;i++){
            if(d[i]==Integer.MAX_VALUE)return -1;
            max=Math.max(max,d[i]);
        }
        return max;
    }
}