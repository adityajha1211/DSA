class Solution {
    public int[][] generateMatrix(int n) {
     int[][] ans = new int[n][n];
     int count = 1;
     int firstRow = 0, lastRow = n-1,firstCol = 0,lastCol = n-1;
      while(firstRow<=lastRow && firstCol<=lastCol){
            for(int j = firstCol;j<=lastCol;j++) ans[firstRow][j] = count++;
            firstRow++;
            if(firstRow>lastRow || firstCol>lastCol) break;
            for(int i = firstRow;i<=lastRow;i++) ans[i][lastCol] = count++;
            lastCol--;
            if(firstRow>lastRow || firstCol>lastCol) break;
            for(int j = lastCol;j>=firstCol;j--) ans[lastRow][j] = count++;
            lastRow--;
            if(firstRow>lastRow || firstCol>lastCol) break;
            for(int i = lastRow;i>=firstRow;i--) ans[i][firstCol] = count++;
            firstCol++;
        }
        return ans;
    }
}