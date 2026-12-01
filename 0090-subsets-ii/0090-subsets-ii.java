class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        HashSet<List<Integer>> ans=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>();
        Arrays.sort(nums);
        generateSubsets(0,nums,list,ans,nums.length);
        return new ArrayList<>(ans);
    }
    void generateSubsets(int ind,int[] nums,List<Integer> list,Set<List<Integer>> ans,int n){
        if(ind==n){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[ind]);
        generateSubsets(ind+1,nums,list,ans,nums.length);
        list.remove(list.size()-1);
        generateSubsets(ind+1,nums,list,ans,nums.length);
    }
}