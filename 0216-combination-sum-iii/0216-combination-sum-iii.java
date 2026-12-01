class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        generateCombinations(1,0,0,k,list,ans,n);
        return ans;
    }
    void generateCombinations(int curr,int sum,int count,int k,List<Integer> list,List<List<Integer>> ans,int n){
        if(sum>n) return;
        if(count==k){
            if(sum==n){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(curr>9) return;
        list.add(curr);
        sum+=curr;
        count++;
        generateCombinations(curr+1,sum,count,k,list,ans,n);
        list.remove(list.size()-1);
        sum-=curr;
        count--;
        generateCombinations(curr+1,sum,count,k,list,ans,n);
    }
}