class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> ans=new ArrayList<>();
        expressionsGenerator(0,(long)0,num,(long)0,target,ans,"");
        return ans;
    }
    void expressionsGenerator(int ind,Long prev,String num,Long result,int target,List<String> ans,String s){
        if(ind==num.length()){
            if(result==target){
                ans.add(s);
            }
            return;
        }
        for(int i=ind;i<num.length();i++){
            if(i>ind && num.charAt(ind)=='0') break;
            Long curr=Long.parseLong(num.substring(ind,i+1));
            if(ind==0){
                expressionsGenerator(i+1,curr,num,curr,target,ans,""+curr);
            }else{
                expressionsGenerator(i+1,curr,num,result+curr,target,ans,s+"+"+curr);
                expressionsGenerator(i+1,-curr,num,result-curr,target,ans,s+"-"+curr);
                expressionsGenerator(
                    i+1,prev*curr,num,result-prev+prev*curr,target,ans,s+"*"+curr
                );
            }
        }
    }
}