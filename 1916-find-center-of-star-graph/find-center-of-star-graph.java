class Solution {
    public int findCenter(int[][] nums) {
        HashSet<Integer> ans = new HashSet<>();
        int[] ok = new int[4];
        int jha1 = nums[0][0];
        int jha2 = nums[0][1];
        int jha3 = nums[1][0];
        int jha4 = nums[1][1];
        ok[0] = jha1;
        ok[1] = jha2;
        ok[2] = jha3;
        ok[3] = jha4;
        for(int i = 0;i<ok.length;i++){
            int a = ok[i];
            if(ans.contains(a)) return a;
            else ans.add(a);
        }
        return -1;
    }
}