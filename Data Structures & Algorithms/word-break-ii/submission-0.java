class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        HashSet<String> set = new HashSet<>();
        for(String word: wordDict){
            set.add(word);
        }
        List<String> res = new ArrayList<>();
        backtrack(s,set,res,new StringBuilder(),0);
        return res;
    } 
    public void backtrack(String s, HashSet<String> set, List<String> res, StringBuilder sb, int ind){
        if(ind == s.length()){
            sb.deleteCharAt(sb.length() - 1);
            res.add(sb.toString());
            sb.append(" ");
            return;
        }
        
        StringBuilder part = new StringBuilder();
        for(int i=ind; i<s.length(); i++){
            part.append(s.charAt(i));
            if(set.contains(part.toString())){
                sb.append(part);
                sb.append(" ");
                backtrack(s,set,res,sb,i+1);
                sb.delete(sb.length()-part.length()-1,sb.length());
            }
        }        
    }
}