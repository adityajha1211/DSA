class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int[][] jha = new int[n][n];
        Queue<int[]> ans = new LinkedList<>();
        for(int i = 0;i<n;i++){
            for(int j = 0;j<n;j++){
                if(grid[i][j]==1){
                    ans.offer(new int[]{i,j});
                    jha[i][j] = 0;
                }
            }
        }
       int[][] ok = {{-1,0},{1,0},{0,-1},{0,1}};
       while(!ans.isEmpty()){
        int[] curr = ans.poll();
        int row = curr[0];
        int col = curr[1];
        for(int[] dir: ok){
            int newRow = row+dir[0];
            int newCol = col + dir[1];
            if(newRow<0|| newRow>=n || newCol<0 || newCol>=n) continue;
            if(grid[newRow][newCol]==0 && jha[newRow][newCol]==0 ){
                jha[newRow][newCol]=jha[row][col]+1;
                ans.offer(new int[]{newRow,newCol});
            }
        }
       }
       int max = Integer.MIN_VALUE;
       for(int i = 0;i<n;i++){
        for(int j = 0;j<n;j++){
            max = Math.max(max,jha[i][j]);
        }
       }
       if(max==0) return -1;
       else return max;
    }
}