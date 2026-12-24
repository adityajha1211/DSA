class Solution {
    int[][] dir = {
        {-1,0},{1,0},{0,-1},{0,1}
        };
    public List<List<Integer>> pacificAtlantic(int[][] nums) {
       int n = nums.length;
       int m = nums[0].length;
       boolean[][] pacific = new boolean[n][m];
       boolean[][] atlantic = new boolean[n][m];
       for(int i = 0;i<n;i++){
         dfs(i,0,pacific,nums);
       }
        for(int i = 0;i<m;i++){
         dfs(0,i,pacific,nums);
       }
        for(int i = 0;i<n;i++){
        dfs(i,m-1,atlantic,nums);
       }
        for(int i = 0;i<m;i++){
        dfs(n-1,i,atlantic,nums);
       }
       List<List<Integer>> ans = new ArrayList<>();
       for(int i = 0;i<n;i++){
        for(int j = 0;j<m;j++){
            if(pacific[i][j] && atlantic[i][j]) ans.add(Arrays.asList(i,j));
        }
       }
       return ans;
    }
    private void dfs(int i, int j,boolean[][] visited, int[][] nums){
        visited[i][j] = true;
        for(int[] d:dir){
            int newRow = i+d[0];
            int newCol = j+d[1];
            if(newRow<0 || newRow>=nums.length || newCol<0 || newCol>=nums[0].length) continue;
            if(visited[newRow][newCol]) continue;
            if(nums[newRow][newCol]>= nums[i][j]) dfs(newRow, newCol, visited, nums);
        }
    }
}