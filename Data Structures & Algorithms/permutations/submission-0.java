class Solution {
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> list= new ArrayList<>();
        int[] taken= new int[n];
        f(nums,taken,list,ans);
        return ans;
    }
    public void f(int[] nums, int[] taken, List<Integer> list, List<List<Integer>> ans){
        int n=nums.length;
        if(list.size()==n){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=0; i<n; i++){
            if(taken[i]!=0){
                continue;
            }
            list.add(nums[i]);
            taken[i]=1;
            f(nums,taken,list,ans);
            list.remove(list.size()-1);
            taken[i]=0;
        }
    }
}
