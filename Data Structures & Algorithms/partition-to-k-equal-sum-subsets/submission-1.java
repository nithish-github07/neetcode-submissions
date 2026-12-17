class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int n = nums.length;
        Integer[] arr = new Integer[n];
        for(int i=0; i<n; i++){
            arr[i] = nums[i];
        }

        Arrays.sort(arr,Collections.reverseOrder());

        for(int i=0; i<n; i++){
            nums[i] = arr[i];
        }

        int target = 0;
        for(int num: nums){
            target += num;
        }
        if(target % k != 0) return false;
        target /= k;
        if(nums[0] > target) return false;

        return backtrack(nums,target,k,0,0,new boolean[n]);
    }

    public boolean backtrack(int[] nums, int target, int k, int currSum, int sides, boolean[] visited){
        if(sides == k){
            return true;
        }
        if(currSum == target){
            sides++;
            currSum = 0;
        }
        if(sides == k){
            return true;
        }

        if(currSum > target){
            return false;
        }
        
        int prev = -1;
        for(int i=0; i<nums.length; i++){
            if(!visited[i] && nums[i] != prev){
                visited[i] = true;
                if(backtrack(nums,target,k,currSum+nums[i],sides,visited)){
                    return true;
                }
                visited[i] = false;
                prev = nums[i];
                if(currSum == 0){
                    break;
                }
            } 
        }

        return false;
    }
}