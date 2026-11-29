class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> path= new ArrayList<>();
        f(nums, 0, target, path, ans);
        return ans;
    }
    public void f(int[] nums, int idx, int target, List<Integer> path, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(path));
            return;
        }
        if(target<0 || idx==nums.length){
            return;
        }
        
       if(target>0){
          path.add(nums[idx]);
          f(nums, idx, target-nums[idx], path, ans);
          path.remove(path.size()-1);
       }
       f(nums, idx+1, target, path, ans);
    }
}
