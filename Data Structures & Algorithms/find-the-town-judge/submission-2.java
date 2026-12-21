class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] res = new int[n+1];
        for(int[] edge: trust){
            res[edge[0]]--;
            res[edge[1]]++;
        }   

        for(int i=1; i<=n; i++){
            if(res[i] == n-1){
                return i;
            }
        }

        return -1;
    }
}