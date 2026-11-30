class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> path= new ArrayList<>();
        f(0,nums,path,ans);
        return ans;
    }
    public void f(int idx, int[] nums, List<Integer> path, List<List<Integer>> ans){
        int n=nums.length;
        if(idx==n){
            ans.add(new ArrayList<>(path));
            return;
        }
        path.add(nums[idx]);
        f(idx+1,nums,path,ans);
        path.remove(path.size()-1);
        while(idx<n-1 && nums[idx]==nums[idx+1]){
            idx++;
        }
        f(idx+1,nums,path,ans);
    }
}
