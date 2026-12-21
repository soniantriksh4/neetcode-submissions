class Solution {
    public int numIslands(char[][] grid) {
        if ( grid == null || grid.length == 0){
            return 0;
        }
      int rows = grid.length;
      int cols = grid[0].length;
      boolean [][]  visited = new boolean [rows][cols];// tracks explored cells.
      int count = 0;
      for ( int i = 0; i< rows;i++){
        for ( int j = 0;j< cols; j++ ){
            if(grid [i][j] == '1' && !visited [i][j]) {
                count ++;
                dfs (grid ,i,j, visited);
            }
        }
      }
      return count;
    }
    private void dfs (char [] [] grid,int i, int j,boolean[][] visited){
        visited [i] [j]= true;
        int rows= grid.length;
        int cols = grid[0].length;
        if ( i -1 >= 0 && grid[i - 1][j] == '1'
                && !visited[i - 1][j]) {
            dfs(grid, i - 1, j, visited);
        }

        // Down
        if (i + 1 < rows && grid[i + 1][j] == '1'
                && !visited[i + 1][j]) {
            dfs(grid, i + 1, j, visited);
        }

        // Left
        if (j - 1 >= 0 && grid[i][j - 1] == '1'
                && !visited[i][j - 1]) {
            dfs(grid, i, j - 1, visited);
        }

        // Right
        if (j + 1 < cols && grid[i][j + 1] == '1'
                && !visited[i][j + 1]) {
            dfs(grid, i, j + 1, visited);
        }
    }
}
