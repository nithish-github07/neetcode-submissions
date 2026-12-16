class Solution {
    public boolean makesquare(int[] matchsticks) {
        int n = matchsticks.length;
        Integer[] arr = new Integer[n];
        for(int i=0; i<n; i++){
            arr[i] = matchsticks[i];
        }
        Arrays.sort(arr,Collections.reverseOrder());
        int sum = 0;
        for(int i=0; i<n; i++){
            matchsticks[i] = arr[i];
            sum += arr[i];
        }

        if(sum % 4 != 0) return false;

        int target = sum / 4;

        if(matchsticks[0] > target) return false;

        return backtrack(matchsticks, new boolean[n], target, 0, 0);

    }

    public boolean backtrack(int[] matchsticks, boolean[] visited, int target, int sideSum, int sidesCompleted){
        if(sidesCompleted == 4){
            return true;
        }
        if(sideSum == target){
            sidesCompleted++;
            sideSum = 0;
        }
        if(sidesCompleted == 4){
            return true;
        }
        if(sideSum > target){
            return false;
        }
        int prev = -1;
        for(int i=0; i<matchsticks.length; i++){
            if(!visited[i] && matchsticks[i] != prev){
                visited[i] = true;
                if(backtrack(matchsticks,visited,target,sideSum + matchsticks[i],sidesCompleted)){
                    return true;
                }
                visited[i] = false;
                prev = matchsticks[i];
                if(sideSum == 0){
                    break;
                }
            } 
            
        }
        

        return false;
    }
}