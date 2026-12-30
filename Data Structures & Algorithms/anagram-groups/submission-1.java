class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String str: strs){
            char[] array = str.toCharArray();
            Arrays.sort(array);
            String sorted = new String(array);

            map.computeIfAbsent(sorted, k->new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
        }
}
