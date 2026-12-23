class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int[][] ans = new int[r][c];
        if(r*c>mat.length*mat[0].length || r*c<mat.length*mat[0].length) return mat;
        ArrayList<Integer> jha = new ArrayList<>();
        for(int i = 0;i<mat.length;i++){
            for(int j = 0;j<mat[0].length;j++){
                jha.add(mat[i][j]);
            }
        }
        int sankalp = 0;
        for(int i = 0;i<ans.length;i++){
            for(int j = 0;j<ans[0].length;j++){
                ans[i][j] = jha.get(sankalp++);
            }
        }
        return ans;
    }
}