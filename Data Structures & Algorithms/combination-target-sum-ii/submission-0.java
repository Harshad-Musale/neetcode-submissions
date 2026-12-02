class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> path= new ArrayList<>();
        f(0,0,candidates,path,ans,target);
        return ans;
    }
    public void f(int idx, int sum, int[] candidates, List<Integer> path, List<List<Integer>> ans, int target){
        int n=candidates.length;
         if(sum==target){
            ans.add(new ArrayList<>(path));
            return;
        }
        if(sum>target || idx==n){
            return;
        }
        //sum+=candidates[i];
        path.add(candidates[idx]);
        f(idx+1,sum+candidates[idx],candidates,path,ans,target);
        while(idx<n-1 && candidates[idx]==candidates[idx+1]){
            idx++;
        }
        path.remove(path.size()-1);
        f(idx+1,sum, candidates, path, ans,target);
    }
}
