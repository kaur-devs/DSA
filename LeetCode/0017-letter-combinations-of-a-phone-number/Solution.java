class Solution {
    List<String> result = new ArrayList<>();
    String maps[] = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        StringBuilder sb = new StringBuilder();
        findCombinations(digits,sb,0);
        return result;
    }
    public void findCombinations(String digits,StringBuilder sb,int idx){
        if(idx==digits.length()){
            result.add(sb.toString());
            return;
        }
        String code = maps[digits.charAt(idx)-'0'];
        for(int i=0;i<code.length();i++){
            sb.append(code.charAt(i));
            findCombinations(digits,sb,idx+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}