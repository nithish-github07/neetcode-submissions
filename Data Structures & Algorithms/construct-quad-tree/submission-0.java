/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    public Node construct(int[][] grid) {
        Node root = rec(grid,0,0,grid.length);
        return root;
    }
    public Node rec(int[][] grid,int r, int c,int n){
        boolean allSame = true;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[r][c] != grid[r+i][c+j]){
                    allSame = false;
                    break;
                }
            }
            if(!allSame) break;
        }

        if(allSame){
            boolean val = false;
            if(grid[r][c] == 1){
                val = true;
            }
            return new Node(val,true);
        }
        else{
            n = n / 2;
            Node topleft = rec(grid,r,c,n);
            Node topright = rec(grid,r,c+n,n);
            Node bottomleft = rec(grid,r+n,c,n);
            Node bottomright = rec(grid,r+n,c+n,n);

            return new Node(false,false,topleft,topright,bottomleft,bottomright);
        }
    }
}