class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> ans = new HashSet<>();
        for(int i = 0;i<nums.length;i++){
            ans.add(nums[i]);
        }
        for(int i = 0;i<nums.length;i++){
            int jha = Reverse(nums[i]);
            if(!ans.contains(jha)) return nums[i];
        }
        return -1;
    }
    private int Reverse(int n){
        int num = 0;
        while(n!=0){
            int ok = n%10;
            num = num*10 + ok;
            n = n/10;
        }
        return num;
    }
}