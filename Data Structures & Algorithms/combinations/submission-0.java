class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combine(int n, int k) {
        res = new ArrayList<>();
        combination(n,k,0,1,new ArrayList<>());
        return res;
    }

    public void combination(int n, int k, int count, int ind, List<Integer> list){
        if(count == k){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i=ind; i<=n; i++){
            list.add(i);
            combination(n,k,count+1,i+1,list);
            list.remove(list.size() - 1);
        }
    }
}