class Solution {
    public String kthDistinct(String[] nums, int k) {
        HashMap<String,Integer> ans = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            ans.put(nums[i],ans.getOrDefault(nums[i],0)+1);
        }
        ArrayList<String> jha = new ArrayList<>();
        for(int i = 0;i<nums.length;i++){
            if(ans.get(nums[i])==1) jha.add(nums[i]);
        }
        if(jha.size()<k) return "";
        return jha.get(k-1);
    }
}