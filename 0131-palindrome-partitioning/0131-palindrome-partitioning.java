class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        List<String> list=new ArrayList<>();
        partitionsGenerator(0,s,list,ans,s.length());
        return ans;
    }
    boolean isPalindrome(String str){
        int l=0;
        int r=str.length()-1;
        while(l<r){
            if(str.charAt(l)==str.charAt(r)){
                l++;
                r--;
            }else{
                return false;
            }
        }
        return true;
    }
    void partitionsGenerator(int p,String s,List<String> list,List<List<String>> ans,int n){
        if(p==n){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=p;i<n;i++){
            if(!isPalindrome(s.substring(p,i+1))) continue;
            list.add(s.substring(p,i+1));
            partitionsGenerator(i+1,s,list,ans,n);
            list.remove(list.size()-1);
        }
    }
}