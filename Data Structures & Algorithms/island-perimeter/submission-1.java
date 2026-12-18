class Solution {
    public int islandPerimeter(int[][] grid) {
        int res = 0;
        int m = grid.length;
        int n = grid[0].length;
        outerloop:
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    res = dfs(grid,i,j,new boolean[m][n],0);
                    break outerloop;
                }
            }
        }

        return res;
    }
    public int dfs(int[][] grid, int r, int c, boolean[][] visited, int perim){
        if(r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != 1){
            return 1;
        }   
        if(visited[r][c]){
            return 0;
        }
        visited[r][c] = true;
        int[][] d = {{-1,0},{1,0},{0,-1},{0,1}};
        for(int i=0; i<4; i++){
            int nr = r + d[i][0], nc = c + d[i][1];
            perim += dfs(grid,nr,nc,visited,0);
        }

        return perim;
    }
}