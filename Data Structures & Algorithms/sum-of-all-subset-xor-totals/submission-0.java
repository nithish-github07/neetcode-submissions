class Solution {
    int res;
    public int subsetXORSum(int[] nums) {
        res = 0;
        backtrack(nums,0,0);
        return res;
    }

    public void backtrack(int[] nums, int ind, int xor){
        res += xor;
        for(int i=ind; i<nums.length; i++){
            xor = xor ^ nums[i];
            backtrack(nums,i+1,xor);
            xor = xor ^ nums[i];
        }
    }
}