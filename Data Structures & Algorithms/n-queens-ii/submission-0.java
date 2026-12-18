class Solution {
    int count;
    public int totalNQueens(int n) {
        count = 0;
        backtrack(n,new int[n],0);
        return count;
    }
    public void backtrack(int n, int[] pos, int Q){
        if(Q == n){
            count++;
            return;
        }

        for(int i=0; i<n; i++){
            if(checkPos(i,Q,pos)){
                pos[Q] = i;
                backtrack(n,pos,Q+1);
            }
        }
    }
    public boolean checkPos(int currPos, int Q, int[] pos){
        for(int i=0; i<Q; i++){
            if(currPos == pos[i] || (Math.abs(i-Q) == Math.abs(currPos-pos[i]))) return false;
        }
        return true;
    }
}