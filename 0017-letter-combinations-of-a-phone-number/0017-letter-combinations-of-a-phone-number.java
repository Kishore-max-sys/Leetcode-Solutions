class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length()==0) return ans;
        String[] letters={"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        generateCombinations(0,"",digits,letters,ans,digits.length());
        return ans;
    }
    void generateCombinations(int ind,String str,String digits,String[] letters,
    List<String> ans,int n){
        if(ind==n){
            ans.add(str);
            return;
        }
        int num=digits.charAt(ind)-'0';
        String s=letters[num-2];
        for(char ch:s.toCharArray()){
            generateCombinations(ind+1,str+ch,digits,letters,ans,n);
        }
    }
}