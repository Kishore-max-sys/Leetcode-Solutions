class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();
        Arrays.sort(nums);
        generateSubsets(0,nums,list,ans,nums.length);
        return new ArrayList<>(ans);
    }
    void generateSubsets(int ind,int[] nums,List<Integer> list,List<List<Integer>> ans,int n){
        ans.add(new ArrayList<>(list));
        for(int i=ind;i<n;i++){
            if(i>ind && nums[i]==nums[i-1]) continue;
            list.add(nums[i]);
            generateSubsets(i+1,nums,list,ans,nums.length);
            list.remove(list.size()-1);
        }
    }
}