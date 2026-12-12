class Solution {
    int c;
    int[][] arr;
    public int totalNQueens(int n) {
        c=0;
        arr=new int[n][n];
        hi(n,0);
        return c;
        
    }
    public void hi(int n,int index){
        if(index==n){c++;return;}
        for(int i=0;i<n;i++){
            if(issafe(n,index,i)){
                arr[index][i]=1;
                hi(n,index+1);
                arr[index][i]=0;
            }
        }
    }
    public boolean issafe(int v,int r,int c){
        for(int i=0;i<r;i++){if(arr[i][c]==1)return false;}
        for(int i=r-1,j=c-1;i>=0&& j>=0 ;i--,j--){
            if(arr[i][j]==1)return false;
        }
        for(int i=r-1,j=c+1;i>=0&& j<v ;i--,j++){
            if(arr[i][j]==1)return false;
        }
        return true;
    }

}