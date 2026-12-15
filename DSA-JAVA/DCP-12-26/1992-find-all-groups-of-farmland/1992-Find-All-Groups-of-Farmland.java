class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        List<List<Integer>> a=new ArrayList<>();
        Queue<int[]> q=new LinkedList<>();
        boolean[][] v=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int maxr=i;
                int minr=i;
                int maxc=j;
                int minc=j;
                if(land[i][j]==1 && !v[i][j]){q.add(new int[]{i,j});v[i][j]=true;
            
        
        while(!q.isEmpty()){
            int[] v1=q.poll();
            int e=v1[0];
            int f=v1[1];
            minr=Math.min(minr,e);
            minc=Math.min(minc,f);
            maxr=Math.max(maxr,e);
            maxc=Math.max(maxc,f);
            if(e-1>=0 && land[e-1][f]==1 && !v[e-1][f]){
                q.add(new int[]{e-1,f});
                v[e-1][f]=true;
            }
            if(f+1<n && land[e][f+1]==1 && !v[e][f+1]){
                q.add(new int[]{e,f+1});
                v[e][f+1]=true;
            }
            if(f-1>=0 && land[e][f-1]==1 && !v[e][f-1]){
                q.add(new int[]{e,f-1});
                v[e][f-1]=true;
            }
            if(e+1<m && land[e+1][f]==1 && !v[e+1][f]){
                q.add(new int[]{e+1,f});
                v[e+1][f]=true;
            }
        }
        a.add(Arrays.asList(minr,minc,maxr,maxc));
        }
    }}
    int[][] arr=new int[a.size()][4];
    for(int i=0;i<arr.length;i++){
        for(int j=0;j<arr[0].length;j++){
            arr[i][j]=a.get(i).get(j);
        }
    }
  return arr;

}
}