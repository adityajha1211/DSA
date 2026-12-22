class Solution {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int n = grid1.length;
        int m = grid1[0].length;
        int count = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid2[i][j]==1){
                   if(dfs(i,j,grid2,grid1,n,m)) count++;
                }
            }
        }
        return count;
    }
    private boolean dfs(int i, int j,int[][] grid2,int[][] grid1,int n, int m){
     if(i<0 || i>=n || j<0 || j>=m || grid2[i][j]==0) return true;
     grid2[i][j] = 0;
     boolean jha = (grid1[i][j]==1);
     jha &= dfs(i-1,j,grid2,grid1,n,m);
     jha &= dfs(i+1,j,grid2,grid1,n,m);
     jha &= dfs(i,j-1,grid2,grid1,n,m);
     jha &= dfs(i,j+1,grid2,grid1,n,m);
     return jha;
    }
}