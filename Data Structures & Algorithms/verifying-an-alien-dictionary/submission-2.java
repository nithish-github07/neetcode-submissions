class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int n = words.length;
        int[] map = new int[26];
        for(int i=0; i<26; i++){
            map[order.charAt(i) - 'a'] = i;
        }
        boolean res = true;

        for(int i=0; i<n-1; i++){
            String word1 = words[i]; int l1 = word1.length();
            String word2 = words[i+1]; int l2 = word2.length();
            int ind = 0;
            
            while(ind < l1 && ind < l2 && word1.charAt(ind) == word2.charAt(ind)){
                ind++;
            }

            if((ind == l1 && ind == l2) || ind == l1){
                continue;
            }
            else if(ind == l2){
                res = false;
                break;
            }
            else{   
                if(map[word1.charAt(ind) - 'a'] > map[word2.charAt(ind) - 'a']){
                    res = false;
                    break;
                }
            }
        }

        return res;
    }
}