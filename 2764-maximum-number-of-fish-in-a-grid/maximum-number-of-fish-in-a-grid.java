class Solution {
    public int findMaxFish(int[][] nums) {
        int n = nums.length;
        int m = nums[0].length;
        int max = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(nums[i][j]!=0){
                   int sum = dfs(i,j,nums,n,m);
                    max = Math.max(max,sum);
                }
            }
        }
        return max;
    }
    private int dfs(int i,int j, int[][] nums,int n, int m){
        if(i<0 || i>=n || j<0 || j>=m || nums[i][j]==0) return 0;
        int sum = nums[i][j];
        nums[i][j] = 0;
        sum+=dfs(i-1,j,nums,n,m);
        sum+=dfs(i+1,j,nums,n,m);
        sum+=dfs(i,j-1,nums,n,m);
        sum+=dfs(i,j+1,nums,n,m);
        return sum;
    }
}