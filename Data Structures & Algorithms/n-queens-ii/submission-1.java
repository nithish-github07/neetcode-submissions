class Solution {
    public int totalNQueens(int n) {
        return backtrack(n,0,new int[n],0);
        
    }
    public int backtrack(int n, int count, int[] pos, int Q){
        if(Q == n){
            count++;
            return count;
        }

        for(int i=0; i<n; i++){
            if(checkPos(i,Q,pos)){
                pos[Q] = i;
                count = backtrack(n,count,pos,Q+1);
            }
        }

        return count;
    }
    public boolean checkPos(int currPos, int Q, int[] pos){
        for(int i=0; i<Q; i++){
            if(currPos == pos[i] || (Math.abs(i-Q) == Math.abs(currPos-pos[i]))) return false;
        }
        return true;
    }
}