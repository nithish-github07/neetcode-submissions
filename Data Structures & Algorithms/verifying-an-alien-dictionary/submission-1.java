class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int n = words.length;
        String[] arr = new String[n];
        for(int i=0; i<n; i++){
            arr[i] = words[i];
        }

        HashMap<Character,Integer> map = new HashMap<>();
        int k=1;
        for(char ch: order.toCharArray()){
            map.put(ch,k++);
        }

        Arrays.sort(arr,(a,b) -> {
            int i=0;
            while(i < a.length() && i < b.length() && a.charAt(i) == b.charAt(i)){
                i++;
            }
            if(i == a.length() && i == b.length()){
                return 0;
            }
            else if(i == a.length()){
                return -1;
            }
            else if(i == b.length()){
                return 1;
            }
            else{
                return Integer.compare(map.get(a.charAt(i)), map.get(b.charAt(i)));
            }
        });

        for(int i=0; i<n; i++){
            if(!arr[i].equals(words[i])){
                return false;
            }
        }

        return true;
    }
}