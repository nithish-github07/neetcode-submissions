class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permuteUnique(int[] nums) {
        res = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums,new ArrayList<>(), new boolean[nums.length]);
        return res;
    }
    public void backtrack(int[] nums, List<Integer> list, boolean[] visited){
        if(list.size() == nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=0; i<nums.length; i++){
            if(!visited[i]){
                if(i > 0 && (!visited[i-1] && nums[i] == nums[i-1])){
                   continue;
                }

                visited[i] = true;
                list.add(nums[i]);
                backtrack(nums,list,visited);
                list.remove(list.size() - 1);
                visited[i] = false;
            }
            
            
        }
    }
}