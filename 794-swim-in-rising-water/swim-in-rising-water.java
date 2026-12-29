class Solution {
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] visited = new boolean[n][n];
        PriorityQueue<int[]> ans = new PriorityQueue<>((a,b)->a[0]-b[0]);
        ans.offer(new int[]{grid[0][0],0,0});
        int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};

        while(!ans.isEmpty()){
            int[] current = ans.poll();
            int time = current[0];
            int row = current[1];
            int column = current[2];
            if(visited[row][column]) continue;
            visited[row][column] = true;
            if(row == n-1 && column == n-1) return time;
            for(int[] jha: dir){
                int newRow = row+jha[0];
                int newCol = column+jha[1];
                if(newRow<0 || newRow>=n || newCol<0 || newCol>=n || visited[newRow][newCol]) continue;
                int newTime = Math.max(time,grid[newRow][newCol]);
                ans.offer(new int[]{newTime,newRow,newCol});
            }
        }
        return -1;
    }
}